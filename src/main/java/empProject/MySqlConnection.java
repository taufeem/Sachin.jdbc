package empProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MySqlConnection {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","root");
		
		Statement statement = conn.createStatement();
		
		statement.executeUpdate("insert into employee(empId,name,email,salary)values(2,'amitabh','amitabh@gmail.com',67543)");

	}

}