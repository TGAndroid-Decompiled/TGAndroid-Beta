package defpackage;
public final class cw2 {
    public String a;

    public static cw2 a(t68 t68Var) {
        String str;
        String str2;
        t68Var.O(2);
        int A = t68Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((t68Var.A() >> 3) & 31);
        if (i != 4 && i != 5 && i != 7 && i != 8) {
            if (i == 9) {
                str = "dvav";
            } else if (i == 10) {
                str = "dav1";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        StringBuilder sb = new StringBuilder(str);
        String str3 = ".";
        if (i >= 10) {
            str2 = ".";
        } else {
            str2 = ".0";
        }
        sb.append(str2);
        sb.append(i);
        if (A2 < 10) {
            str3 = ".0";
        }
        sb.append(str3);
        sb.append(A2);
        String sb2 = sb.toString();
        ?? obj = new Object();
        obj.a = sb2;
        return obj;
    }
}
