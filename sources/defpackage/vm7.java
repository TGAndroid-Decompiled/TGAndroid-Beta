package defpackage;
public final class vm7 {
    public final en7 a;
    public final int b;
    public final int c;
    public final int d;
    public final wa7 e;

    public vm7(wa7 wa7Var, en7 en7Var, int i, int i2, int i3) {
        this.e = wa7Var;
        this.a = en7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        en7 en7Var = this.a;
        en7 en7Var2 = en7.BYTE;
        int i = this.d;
        if (en7Var == en7Var2) {
            sm4 sm4Var = (sm4) this.e.d;
            int i2 = this.b;
            return ((String) sm4Var.c).substring(i2, i + i2).getBytes(((mw3) sm4Var.d).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        en7 en7Var = this.a;
        sb.append(en7Var);
        sb.append('(');
        sm4 sm4Var = (sm4) this.e.d;
        if (en7Var == en7.ECI) {
            sb.append(((mw3) sm4Var.d).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) sm4Var.c).substring(i2, i + i2);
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
