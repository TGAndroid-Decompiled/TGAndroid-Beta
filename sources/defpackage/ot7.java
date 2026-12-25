package defpackage;
public final class ot7 {
    public final xt7 a;
    public final int b;
    public final int c;
    public final int d;
    public final z63 e;

    public ot7(z63 z63Var, xt7 xt7Var, int i, int i2, int i3) {
        this.e = z63Var;
        this.a = xt7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        xt7 xt7Var = this.a;
        xt7 xt7Var2 = xt7.BYTE;
        int i = this.d;
        if (xt7Var == xt7Var2) {
            tq4 tq4Var = (tq4) this.e.d;
            int i2 = this.b;
            return ((String) tq4Var.b).substring(i2, i + i2).getBytes(((rz3) tq4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        xt7 xt7Var = this.a;
        sb.append(xt7Var);
        sb.append('(');
        tq4 tq4Var = (tq4) this.e.d;
        if (xt7Var == xt7.ECI) {
            sb.append(((rz3) tq4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) tq4Var.b).substring(i2, i + i2);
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
