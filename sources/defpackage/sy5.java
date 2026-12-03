package defpackage;
public final class sy5 extends y1 {
    public final ry5 a = new zm6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public sy5(int i) {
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
    public final fl0 e() {
        return this.a;
    }

    @Override
    public final im2 h(or3 or3Var) {
        int i;
        int i2 = or3Var.e;
        String str = or3Var.a;
        int length = str.length();
        if (or3Var.g < 4) {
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
            if (i == i4 && z1f.b(' ', str, i2 + i4, length) == length) {
                return new im2(-1, -1, true);
            }
        }
        return im2.a(or3Var.b);
    }
}
