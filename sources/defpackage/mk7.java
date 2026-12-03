package defpackage;
public final class mk7 {
    public final vk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final oo3 e;

    public mk7(oo3 oo3Var, vk7 vk7Var, int i, int i2, int i3) {
        this.e = oo3Var;
        this.a = vk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        vk7 vk7Var = this.a;
        vk7 vk7Var2 = vk7.BYTE;
        int i = this.d;
        if (vk7Var == vk7Var2) {
            qk4 qk4Var = (qk4) this.e.c;
            int i2 = this.b;
            return ((String) qk4Var.b).substring(i2, i + i2).getBytes(((av3) qk4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        vk7 vk7Var = this.a;
        sb.append(vk7Var);
        sb.append('(');
        qk4 qk4Var = (qk4) this.e.c;
        if (vk7Var == vk7.ECI) {
            sb.append(((av3) qk4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) qk4Var.b).substring(i2, i + i2);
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
