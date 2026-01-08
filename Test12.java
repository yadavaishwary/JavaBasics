/**
 * @author yadavaishwary
 *
 */

class Test12
{
	public static void main(String[] args) 
	{
		String s1="aish";
		String s2="aish";

		String s3=new String("aish");

		System.out.println(s1==s2);
		System.out.println(s1==s3);
        
		
		
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));

		System.out.println(s1.hashCode());
		System.out.println(s3.hashCode());
	}
}
