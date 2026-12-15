package defpackage;
public final class h16 extends y1 {
    public final g16 a = new rp6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public h16(int i) {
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
    public final cn2 h(ls3 ls3Var) {
        int i;
        int i2 = ls3Var.e;
        String str = ls3Var.a;
        int length = str.length();
        if (ls3Var.g < 4) {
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
            if (i == i4 && r6f.b(' ', str, i2 + i4, length) == length) {
                return new cn2(-1, -1, true);
            }
        }
        return cn2.a(ls3Var.b);
    }
}
