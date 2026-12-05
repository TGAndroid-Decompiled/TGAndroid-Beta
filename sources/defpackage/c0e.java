package defpackage;

import java.util.Arrays;
public final class c0e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public c0e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                du9 du9Var = new du9((byte) 29, false);
                this.c = du9Var;
                this.d = du9Var;
                this.b = str;
                return;
            default:
                du9 du9Var2 = new du9((byte) 27, false);
                this.c = du9Var2;
                this.d = du9Var2;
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
                du9 du9Var = (du9) ((du9) this.c).d;
                while (du9Var != null) {
                    Object obj = du9Var.c;
                    sb.append(str);
                    String str2 = (String) du9Var.b;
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
                    du9Var = (du9) du9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                du9 du9Var2 = (du9) ((du9) this.c).d;
                while (du9Var2 != null) {
                    Object obj2 = du9Var2.c;
                    sb2.append(str);
                    String str3 = (String) du9Var2.b;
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
                    du9Var2 = (du9) du9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
