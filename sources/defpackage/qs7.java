package defpackage;
public final class qs7 {
    public final zs7 a;
    public final int b;
    public final int c;
    public final int d;
    public final re3 e;

    public qs7(re3 re3Var, zs7 zs7Var, int i, int i2, int i3) {
        this.e = re3Var;
        this.a = zs7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        zs7 zs7Var = this.a;
        zs7 zs7Var2 = zs7.BYTE;
        int i = this.d;
        if (zs7Var == zs7Var2) {
            pp4 pp4Var = (pp4) this.e.d;
            int i2 = this.b;
            return ((String) pp4Var.b).substring(i2, i + i2).getBytes(((ly3) pp4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        zs7 zs7Var = this.a;
        sb.append(zs7Var);
        sb.append('(');
        pp4 pp4Var = (pp4) this.e.d;
        if (zs7Var == zs7.ECI) {
            sb.append(((ly3) pp4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) pp4Var.b).substring(i2, i + i2);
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
