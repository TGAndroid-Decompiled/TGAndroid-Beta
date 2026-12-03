package defpackage;
public final class lk7 {
    public final uk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final no3 e;

    public lk7(no3 no3Var, uk7 uk7Var, int i, int i2, int i3) {
        this.e = no3Var;
        this.a = uk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        uk7 uk7Var = this.a;
        uk7 uk7Var2 = uk7.BYTE;
        int i = this.d;
        if (uk7Var == uk7Var2) {
            pk4 pk4Var = (pk4) this.e.c;
            int i2 = this.b;
            return ((String) pk4Var.b).substring(i2, i + i2).getBytes(((zu3) pk4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        uk7 uk7Var = this.a;
        sb.append(uk7Var);
        sb.append('(');
        pk4 pk4Var = (pk4) this.e.c;
        if (uk7Var == uk7.ECI) {
            sb.append(((zu3) pk4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) pk4Var.b).substring(i2, i + i2);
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
