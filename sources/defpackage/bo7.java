package defpackage;
public final class bo7 {
    public final ko7 a;
    public final int b;
    public final int c;
    public final int d;
    public final ue3 e;

    public bo7(ue3 ue3Var, ko7 ko7Var, int i, int i2, int i3) {
        this.e = ue3Var;
        this.a = ko7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        ko7 ko7Var = this.a;
        ko7 ko7Var2 = ko7.BYTE;
        int i = this.d;
        if (ko7Var == ko7Var2) {
            sl4 sl4Var = (sl4) this.e.d;
            int i2 = this.b;
            return ((String) sl4Var.b).substring(i2, i + i2).getBytes(((zv3) sl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ko7 ko7Var = this.a;
        sb.append(ko7Var);
        sb.append('(');
        sl4 sl4Var = (sl4) this.e.d;
        if (ko7Var == ko7.ECI) {
            sb.append(((zv3) sl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) sl4Var.b).substring(i2, i + i2);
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
