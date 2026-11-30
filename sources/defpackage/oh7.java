package defpackage;
public final class oh7 {
    public final xh7 a;
    public final int b;
    public final int c;
    public final int d;
    public final zm3 e;

    public oh7(zm3 zm3Var, xh7 xh7Var, int i, int i2, int i3) {
        this.e = zm3Var;
        this.a = xh7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        xh7 xh7Var = this.a;
        xh7 xh7Var2 = xh7.BYTE;
        int i = this.d;
        if (xh7Var == xh7Var2) {
            si4 si4Var = (si4) this.e.c;
            int i2 = this.b;
            return ((String) si4Var.b).substring(i2, i + i2).getBytes(((ht3) si4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        xh7 xh7Var = this.a;
        sb.append(xh7Var);
        sb.append('(');
        si4 si4Var = (si4) this.e.c;
        if (xh7Var == xh7.ECI) {
            sb.append(((ht3) si4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) si4Var.b).substring(i2, i + i2);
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
