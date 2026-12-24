package defpackage;
public final class cu7 {
    public final lu7 a;
    public final int b;
    public final int c;
    public final int d;
    public final b73 e;

    public cu7(b73 b73Var, lu7 lu7Var, int i, int i2, int i3) {
        this.e = b73Var;
        this.a = lu7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        lu7 lu7Var = this.a;
        lu7 lu7Var2 = lu7.BYTE;
        int i = this.d;
        if (lu7Var == lu7Var2) {
            vq4 vq4Var = (vq4) this.e.d;
            int i2 = this.b;
            return ((String) vq4Var.b).substring(i2, i + i2).getBytes(((tz3) vq4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        lu7 lu7Var = this.a;
        sb.append(lu7Var);
        sb.append('(');
        vq4 vq4Var = (vq4) this.e.d;
        if (lu7Var == lu7.ECI) {
            sb.append(((tz3) vq4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) vq4Var.b).substring(i2, i + i2);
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
