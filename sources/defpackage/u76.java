package defpackage;
public final class u76 extends x1 {
    public final t76 a = new iw6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public u76(int i) {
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
    public final hn0 e() {
        return this.a;
    }

    @Override
    public final fp2 h(gw3 gw3Var) {
        int i;
        int i2 = gw3Var.e;
        String str = gw3Var.a;
        int length = str.length();
        if (gw3Var.g < 4) {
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
            if (i == i4 && uif.b(' ', str, i2 + i4, length) == length) {
                return new fp2(-1, -1, true);
            }
        }
        return fp2.a(gw3Var.b);
    }
}
