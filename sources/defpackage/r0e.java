package defpackage;

import java.util.Arrays;
public class r0e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public r0e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 6:
                r0e r0eVar = new r0e((byte) 0);
                this.d = r0eVar;
                this.c = r0eVar;
                this.b = str;
                return;
            default:
                op9 op9Var = new op9((byte) 28, false);
                this.c = op9Var;
                this.d = op9Var;
                this.b = str;
                return;
        }
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                op9 op9Var = (op9) ((op9) this.c).d;
                while (op9Var != null) {
                    Object obj = op9Var.c;
                    sb.append(str);
                    String str2 = (String) op9Var.b;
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
                    op9Var = (op9) op9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                r0e r0eVar = (r0e) ((r0e) this.d).d;
                while (r0eVar != null) {
                    Object obj2 = r0eVar.c;
                    sb2.append(str);
                    String str3 = (String) r0eVar.b;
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
                    r0eVar = (r0e) r0eVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public r0e(byte b) {
        this.a = b;
    }
}
