package defpackage;
public final class j06 extends y1 {
    public final i06 a = new uo6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public j06(int i) {
        this.c = i;
    }

    @Override
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override
    public final void d() {
        this.a.g = this.b.toString();
    }

    @Override
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final qm2 h(vr3 vr3Var) {
        int i;
        int i2 = vr3Var.e;
        String str = vr3Var.a;
        int length = str.length();
        if (vr3Var.g < 4) {
            int i3 = i2;
            while (true) {
                if (i3 < length) {
                    if ('$' != str.charAt(i3)) {
                        i = i3 - i2;
                        break;
                    }
                    i3++;
                } else {
                    i = length - i2;
                    break;
                }
            }
            int i4 = this.c;
            if (i == i4 && n4f.b(' ', str, i2 + i4, length) == length) {
                return new qm2(-1, -1, true);
            }
        }
        return qm2.a(vr3Var.b);
    }
}
