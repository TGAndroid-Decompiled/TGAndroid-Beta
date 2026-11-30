package defpackage;

import java.util.Arrays;
public final class jwd {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public jwd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                er9 er9Var = new er9((byte) 29, false);
                this.c = er9Var;
                this.d = er9Var;
                this.b = str;
                return;
            default:
                er9 er9Var2 = new er9((byte) 27, false);
                this.c = er9Var2;
                this.d = er9Var2;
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
                er9 er9Var = (er9) ((er9) this.c).d;
                while (er9Var != null) {
                    Object obj = er9Var.c;
                    sb.append(str);
                    String str2 = (String) er9Var.b;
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
                    er9Var = (er9) er9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                er9 er9Var2 = (er9) ((er9) this.c).d;
                while (er9Var2 != null) {
                    Object obj2 = er9Var2.c;
                    sb2.append(str);
                    String str3 = (String) er9Var2.b;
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
                    er9Var2 = (er9) er9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
