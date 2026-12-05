package defpackage;
public final class cz5 extends y1 {
    public final bz5 a = new jn6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public cz5(int i) {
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
    public final hm2 h(pr3 pr3Var) {
        int i;
        int i2 = pr3Var.e;
        String str = pr3Var.a;
        int length = str.length();
        if (pr3Var.g < 4) {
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
            if (i == i4 && v3f.b(' ', str, i2 + i4, length) == length) {
                return new hm2(-1, -1, true);
            }
        }
        return hm2.a(pr3Var.b);
    }
}
