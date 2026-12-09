package defpackage;
public final class l06 extends y1 {
    public final k06 a = new vo6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public l06(int i) {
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
    public final ql0 e() {
        return this.a;
    }

    @Override
    public final qm2 h(xr3 xr3Var) {
        int i;
        int i2 = xr3Var.e;
        String str = xr3Var.a;
        int length = str.length();
        if (xr3Var.g < 4) {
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
            if (i == i4 && w4f.b(' ', str, i2 + i4, length) == length) {
                return new qm2(-1, -1, true);
            }
        }
        return qm2.a(xr3Var.b);
    }
}
