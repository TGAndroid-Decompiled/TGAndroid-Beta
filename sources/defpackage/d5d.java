package defpackage;

import java.util.regex.Pattern;
public final class d5d {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final n28 a = new n28();
    public final StringBuilder b = new StringBuilder();

    public static String a(n28 n28Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = n28Var.b;
        int i2 = n28Var.c;
        while (i < i2 && !z) {
            char c2 = (char) n28Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && ((c2 < '0' || c2 > '9') && c2 != '#' && c2 != '-' && c2 != '.' && c2 != '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        n28Var.O(i - n28Var.b);
        return sb.toString();
    }

    public static String b(n28 n28Var, StringBuilder sb) {
        c(n28Var);
        if (n28Var.a() == 0) {
            return null;
        }
        String a = a(n28Var, sb);
        if (!a.isEmpty()) {
            return a;
        }
        return String.valueOf((char) n28Var.A());
    }

    public static void c(n28 n28Var) {
        while (true) {
            for (boolean z = true; n28Var.a() > 0 && z; z = false) {
                int i = n28Var.b;
                byte[] bArr = n28Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                    int i2 = n28Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                } else if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            n28Var.O(i2 - n28Var.b);
                        }
                    }
                } else {
                    n28Var.O(1);
                }
            }
            return;
        }
    }
}
