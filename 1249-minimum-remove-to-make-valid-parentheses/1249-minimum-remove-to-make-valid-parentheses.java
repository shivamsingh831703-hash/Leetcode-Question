class Solution {
    public String minRemoveToMakeValid(String s) {

        StringBuilder sb = new StringBuilder(s);

        int open = 0;

        for (int i = 0; i < sb.length(); i++) {

            if (sb.charAt(i) == '(') {
                open++;
            }
            else if (sb.charAt(i) == ')') {
                if (open == 0) {
                    sb.setCharAt(i, '*');
                }
                else {
                    open--;
                }
            }
        }

        for (int i = sb.length() - 1; i >= 0; i--) {

            if (sb.charAt(i) == '(' && open > 0) {
                sb.setCharAt(i, '*');
                open--;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) != '*') {
                ans.append(sb.charAt(i));
            }
        }

        return ans.toString();
    }
}