package defpackage;
public final class ki7 {
    public final ti7 a;
    public final int b;
    public final int c;
    public final int d;
    public final wn3 e;

    public ki7(wn3 wn3Var, ti7 ti7Var, int i, int i2, int i3) {
        this.e = wn3Var;
        this.a = ti7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        ti7 ti7Var = this.a;
        ti7 ti7Var2 = ti7.BYTE;
        int i = this.d;
        if (ti7Var == ti7Var2) {
            bj4 bj4Var = (bj4) this.e.c;
            int i2 = this.b;
            return ((String) bj4Var.b).substring(i2, i + i2).getBytes(((gu3) bj4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ti7 ti7Var = this.a;
        sb.append(ti7Var);
        sb.append('(');
        bj4 bj4Var = (bj4) this.e.c;
        if (ti7Var == ti7.ECI) {
            sb.append(((gu3) bj4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) bj4Var.b).substring(i2, i + i2);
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
