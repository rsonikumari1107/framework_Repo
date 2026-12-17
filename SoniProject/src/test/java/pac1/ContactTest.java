package pac1;

import org.testng.annotations.Test;

public class ContactTest {
	@Test
	public void createcontactTest() 
	
	{   
		
		// maven paramter
        String URL =System.getProperty("url");
        String BROWSER =System.getProperty("browser","chrome"); // default data we can speficy or read it from property file
        String USERNAME =System.getProperty("username");
        String PASSWORD =System.getProperty("password");
        
        System.out.println(URL);
        System.out.println(BROWSER);
        System.out.println(USERNAME);
        System.out.println(PASSWORD);
		System.out.println("execute createcontactTest");
	}
	
	@Test
	public void modifycontactTest() {
		System.out.println("execute modifycontactTest");
	}

}
//mvn test -Durl=http://localhost:8888 -Dbrowser=firefox -Dusername=admin -Dpassword=manager