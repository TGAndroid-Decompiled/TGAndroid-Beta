package defpackage;

import java.util.Arrays;
public final class g0e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public g0e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                ou9 ou9Var = new ou9((byte) 29, false);
                this.c = ou9Var;
                this.d = ou9Var;
                this.b = str;
                return;
            default:
                ou9 ou9Var2 = new ou9((byte) 27, false);
                this.c = ou9Var2;
                this.d = ou9Var2;
                this.b = str;
                return;
        }
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                ou9 ou9Var = (ou9) ((ou9) this.c).d;
                while (ou9Var != null) {
                    Object obj = ou9Var.c;
                    sb.append(str);
                    String str2 = (String) ou9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    ou9Var = (ou9) ou9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                ou9 ou9Var2 = (ou9) ((ou9) this.c).d;
                while (ou9Var2 != null) {
                    Object obj2 = ou9Var2.c;
                    sb2.append(str);
                    String str3 = (String) ou9Var2.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    ou9Var2 = (ou9) ou9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
