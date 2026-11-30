package defpackage;

import java.util.Arrays;
public final class ewd {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public ewd(String str) {
        this.a = (byte) 4;
        uq9 uq9Var = new uq9((byte) 28, false);
        this.c = uq9Var;
        this.d = uq9Var;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                uq9 uq9Var = (uq9) ((uq9) this.c).d;
                String str = "";
                while (uq9Var != null) {
                    Object obj = uq9Var.c;
                    sb.append(str);
                    String str2 = (String) uq9Var.b;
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
                    uq9Var = (uq9) uq9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
