package defpackage;
public final class dl7 {
    public final ml7 a;
    public final int b;
    public final int c;
    public final int d;
    public final uo3 e;

    public dl7(uo3 uo3Var, ml7 ml7Var, int i, int i2, int i3) {
        this.e = uo3Var;
        this.a = ml7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        ml7 ml7Var = this.a;
        ml7 ml7Var2 = ml7.BYTE;
        int i = this.d;
        if (ml7Var == ml7Var2) {
            dl4 dl4Var = (dl4) this.e.c;
            int i2 = this.b;
            return ((String) dl4Var.b).substring(i2, i + i2).getBytes(((fv3) dl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ml7 ml7Var = this.a;
        sb.append(ml7Var);
        sb.append('(');
        dl4 dl4Var = (dl4) this.e.c;
        if (ml7Var == ml7.ECI) {
            sb.append(((fv3) dl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) dl4Var.b).substring(i2, i + i2);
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
