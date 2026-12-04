class Solution {
    public int calPoints(String[] operations) {
    int[] s=new int[operations.length];
    int i=0,sum=0;
    for(String o:operations){
        if(o.equals("C")){
             sum-=s[--i];
        }else if(o.equals("D")){ 
            s[i]=s[i-1]*2;
             sum+=s[i++];
        }else if(o.equals("+")){
            s[i]=s[i-1]+s[i-2];
             sum+=s[i++];
        }else{
             s[i]=Integer.parseInt(o);
        sum+=s[i++];
        } 
    }
    return sum;
    }
}