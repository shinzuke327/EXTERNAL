import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class External {

    static final String URL =
        "jdbc:mysql://localhost:3306/studentdb";

    static final String USER = "root";

    static final String PASSWORD = "pwd123";

    static Connection con;

    static Scanner sc = new Scanner(System.in);

    static void connect() {

        try {

            Class.forName(
                "com.mysql.cj.jdbc.Driver"
            );

            con = DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
            );

            System.out.println(
                "Connected Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    static void create() {

        try {

            Statement stmt =
                con.createStatement();

            stmt.executeUpdate(

                "CREATE TABLE IF NOT EXISTS Students(" +
                "RNO INT PRIMARY KEY," +
                "NAME VARCHAR(20)," +
                "MARK1 INT," +
                "MARK2 INT," +
                "MARK3 INT)"

            );

            System.out.println(
                "Table Created Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    static void insert() {

        try {

            System.out.println(
                "Enter Roll Number:"
            );

            int id = sc.nextInt();

            System.out.println(
                "Enter Name:"
            );

            String name = sc.next();

            System.out.println(
                "Enter 3 Marks:"
            );

            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            PreparedStatement ps =
                con.prepareStatement(

                    "INSERT INTO Students VALUES(?,?,?,?,?)"

                );

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, m1);
            ps.setInt(4, m2);
            ps.setInt(5, m3);

            ps.executeUpdate();

            System.out.println(
                "Record Inserted Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    static void view() {

        try {

            Statement stmt =
                con.createStatement();

            ResultSet rs =
                stmt.executeQuery(
                    "SELECT * FROM Students"
                );

            System.out.println(
                "\nRNO\tNAME\tMARKS"
            );

            while (rs.next()) {

                System.out.println(

                    rs.getInt(1) + "\t" +
                    rs.getString(2) + "\t[" +
                    rs.getInt(3) + "," +
                    rs.getInt(4) + "," +
                    rs.getInt(5) + "]"

                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    static void update() {

        try {

            PreparedStatement ps =
                con.prepareStatement(

                    "UPDATE Students SET NAME=? WHERE RNO=?"

                );

            System.out.println(
                "Enter Roll Number:"
            );

            int rno = sc.nextInt();

            System.out.println(
                "Enter New Name:"
            );

            String name = sc.next();

            ps.setString(1, name);
            ps.setInt(2, rno);

            ps.executeUpdate();

            System.out.println(
                "Record Updated Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    static void delete() {

        try {

            PreparedStatement ps =
                con.prepareStatement(

                    "DELETE FROM Students WHERE RNO=?"

                );

            System.out.println(
                "Enter Roll Number:"
            );

            int rno = sc.nextInt();

            ps.setInt(1, rno);

            ps.executeUpdate();

            System.out.println(
                "Record Deleted Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        connect();

        create();

        while (true) {

            System.out.println(
                "\n1.Insert 2.View 3.Update 4.Delete 5.Exit"
            );

            System.out.print(
                "Enter Choice: "
            );

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    insert();
                    break;

                case 2:
                    view();
                    break;

                case 3:
                    update();
                    break;

                case 4:
                    delete();
                    break;

                case 5:

                    System.out.println(
                        "Exiting..."
                    );

                    try {

                        con.close();

                    } catch (Exception e) {
                    }

                    return;

                default:

                    System.out.println(
                        "Invalid Choice"
                    );
            }
        }
    }
}