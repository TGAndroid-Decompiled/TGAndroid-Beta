package defpackage;
public final class uj7 {
    public final dk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final c27 e;

    public uj7(c27 c27Var, dk7 dk7Var, int i, int i2, int i3) {
        this.e = c27Var;
        this.a = dk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        dk7 dk7Var = this.a;
        dk7 dk7Var2 = dk7.BYTE;
        int i = this.d;
        if (dk7Var == dk7Var2) {
            gk4 gk4Var = (gk4) this.e.d;
            int i2 = this.b;
            return ((String) gk4Var.c).substring(i2, i + i2).getBytes(((xu3) gk4Var.d).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        dk7 dk7Var = this.a;
        sb.append(dk7Var);
        sb.append('(');
        gk4 gk4Var = (gk4) this.e.d;
        if (dk7Var == dk7.ECI) {
            sb.append(((xu3) gk4Var.d).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) gk4Var.c).substring(i2, i + i2);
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
