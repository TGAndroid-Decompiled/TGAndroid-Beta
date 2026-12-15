package defpackage;
public final class tm7 {
    public final cn7 a;
    public final int b;
    public final int c;
    public final int d;
    public final jp3 e;

    public tm7(jp3 jp3Var, cn7 cn7Var, int i, int i2, int i3) {
        this.e = jp3Var;
        this.a = cn7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        cn7 cn7Var = this.a;
        cn7 cn7Var2 = cn7.BYTE;
        int i = this.d;
        if (cn7Var == cn7Var2) {
            tl4 tl4Var = (tl4) this.e.c;
            int i2 = this.b;
            return ((String) tl4Var.b).substring(i2, i + i2).getBytes(((vv3) tl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        cn7 cn7Var = this.a;
        sb.append(cn7Var);
        sb.append('(');
        tl4 tl4Var = (tl4) this.e.c;
        if (cn7Var == cn7.ECI) {
            sb.append(((vv3) tl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) tl4Var.b).substring(i2, i + i2);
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
