package defpackage;
public final class qy5 extends y1 {
    public final py5 a = new xm6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public qy5(int i) {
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
    public final el0 e() {
        return this.a;
    }

    @Override
    public final hm2 h(nr3 nr3Var) {
        int i;
        int i2 = nr3Var.e;
        String str = nr3Var.a;
        int length = str.length();
        if (nr3Var.g < 4) {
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
                return new hm2(-1, -1, true);
            }
        }
        return hm2.a(nr3Var.b);
    }
}
