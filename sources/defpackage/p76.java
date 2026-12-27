package defpackage;
public final class p76 extends x1 {
    public final o76 a = new ew6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public p76(int i) {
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
    public final en0 e() {
        return this.a;
    }

    @Override
    public final zo2 h(cw3 cw3Var) {
        int i;
        int i2 = cw3Var.e;
        String str = cw3Var.a;
        int length = str.length();
        if (cw3Var.g < 4) {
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
            if (i == i4 && j3h.b(' ', str, i2 + i4, length) == length) {
                return new zo2(-1, -1, true);
            }
        }
        return zo2.a(cw3Var.b);
    }
}
