class InvalidAgeException extends Exception{

	InvalidAgeException(String message){
		super(message);
	}
}
public class First {

	public static void validate(int age) throws InvalidAgeException {
		if(age>18)
			System.out.println("adult");
		else
			throw new InvalidAgeException("child is not valid");
	}

	public static void main(String[] args) {
		try {
			validate(10);}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
