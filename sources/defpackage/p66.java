package defpackage;
public final class p66 extends x1 {
    public final o66 a = new bv6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public p66(int i) {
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
    public final hm0 e() {
        return this.a;
    }

    @Override
    public final fo2 h(bv3 bv3Var) {
        int i;
        int i2 = bv3Var.e;
        String str = bv3Var.a;
        int length = str.length();
        if (bv3Var.g < 4) {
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
            if (i == i4 && phf.b(' ', str, i2 + i4, length) == length) {
                return new fo2(-1, -1, true);
            }
        }
        return fo2.a(bv3Var.b);
    }
}
