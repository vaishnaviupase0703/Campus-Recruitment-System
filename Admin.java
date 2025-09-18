import java.sql.Connection;
import java.sql.Statement;

public class Admin {
    public void createTables() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            
            String studentTable = "CREATE TABLE IF NOT EXISTS students (" +
                                  "student_id INT PRIMARY KEY AUTO_INCREMENT," +
                                  "name VARCHAR(50)," +
                                  "email VARCHAR(50)," +
                                  "course VARCHAR(50))";
                                  
            String companyTable = "CREATE TABLE IF NOT EXISTS companies (" +
                                  "company_id INT PRIMARY KEY AUTO_INCREMENT," +
                                  "name VARCHAR(50)," +
                                  "job_title VARCHAR(50))";

            stmt.executeUpdate(studentTable);
            stmt.executeUpdate(companyTable);
            System.out.println("Tables created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
