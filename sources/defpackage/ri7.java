package defpackage;
public final class ri7 {
    public final aj7 a;
    public final int b;
    public final int c;
    public final int d;
    public final cn3 e;

    public ri7(cn3 cn3Var, aj7 aj7Var, int i, int i2, int i3) {
        this.e = cn3Var;
        this.a = aj7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        aj7 aj7Var = this.a;
        aj7 aj7Var2 = aj7.BYTE;
        int i = this.d;
        if (aj7Var == aj7Var2) {
            zi4 zi4Var = (zi4) this.e.c;
            int i2 = this.b;
            return ((String) zi4Var.b).substring(i2, i + i2).getBytes(((lt3) zi4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        aj7 aj7Var = this.a;
        sb.append(aj7Var);
        sb.append('(');
        zi4 zi4Var = (zi4) this.e.c;
        if (aj7Var == aj7.ECI) {
            sb.append(((lt3) zi4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) zi4Var.b).substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < substring.length(); i3++) {
                if (substring.charAt(i3) >= ' ' && substring.charAt(i3) <= '~') {
                    sb2.append(substring.charAt(i3));
                } else {
                    sb2.append('.');
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
