package defpackage;
public final class rj7 {
    public final ak7 a;
    public final int b;
    public final int c;
    public final int d;
    public final un3 e;

    public rj7(un3 un3Var, ak7 ak7Var, int i, int i2, int i3) {
        this.e = un3Var;
        this.a = ak7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        ak7 ak7Var = this.a;
        ak7 ak7Var2 = ak7.BYTE;
        int i = this.d;
        if (ak7Var == ak7Var2) {
            wj4 wj4Var = (wj4) this.e.c;
            int i2 = this.b;
            return ((String) wj4Var.b).substring(i2, i + i2).getBytes(((fu3) wj4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ak7 ak7Var = this.a;
        sb.append(ak7Var);
        sb.append('(');
        wj4 wj4Var = (wj4) this.e.c;
        if (ak7Var == ak7.ECI) {
            sb.append(((fu3) wj4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) wj4Var.b).substring(i2, i + i2);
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
