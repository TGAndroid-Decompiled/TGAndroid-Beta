package defpackage;
public final class jm7 {
    public final sm7 a;
    public final int b;
    public final int c;
    public final int d;
    public final xo3 e;

    public jm7(xo3 xo3Var, sm7 sm7Var, int i, int i2, int i3) {
        this.e = xo3Var;
        this.a = sm7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        sm7 sm7Var = this.a;
        sm7 sm7Var2 = sm7.BYTE;
        int i = this.d;
        if (sm7Var == sm7Var2) {
            hl4 hl4Var = (hl4) this.e.c;
            int i2 = this.b;
            return ((String) hl4Var.b).substring(i2, i + i2).getBytes(((jv3) hl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sm7 sm7Var = this.a;
        sb.append(sm7Var);
        sb.append('(');
        hl4 hl4Var = (hl4) this.e.c;
        if (sm7Var == sm7.ECI) {
            sb.append(((jv3) hl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) hl4Var.b).substring(i2, i + i2);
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
