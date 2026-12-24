package defpackage;
public final class v16 extends y1 {
    public final u16 a = new jq6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public v16(int i) {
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
    public final an2 h(ps3 ps3Var) {
        int i;
        int i2 = ps3Var.e;
        String str = ps3Var.a;
        int length = str.length();
        if (ps3Var.g < 4) {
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
            if (i == i4 && aaf.b(' ', str, i2 + i4, length) == length) {
                return new an2(-1, -1, true);
            }
        }
        return an2.a(ps3Var.b);
    }
}
