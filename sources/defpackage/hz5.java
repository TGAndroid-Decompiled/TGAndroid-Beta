package defpackage;
public final class hz5 extends y1 {
    public final gz5 a = new pn6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public hz5(int i) {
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
    public final ll0 e() {
        return this.a;
    }

    @Override
    public final lm2 h(tr3 tr3Var) {
        int i;
        int i2 = tr3Var.e;
        String str = tr3Var.a;
        int length = str.length();
        if (tr3Var.g < 4) {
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
            if (i == i4 && z3f.b(' ', str, i2 + i4, length) == length) {
                return new lm2(-1, -1, true);
            }
        }
        return lm2.a(tr3Var.b);
    }
}
