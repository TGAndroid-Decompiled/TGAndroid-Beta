package defpackage;
public final class ny5 extends x1 {
    public final my5 a = new an6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public ny5(int i) {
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
    public final cm0 e() {
        return this.a;
    }

    @Override
    public final yk2 h(mr3 mr3Var) {
        int i;
        int i2 = mr3Var.e;
        String str = mr3Var.a;
        int length = str.length();
        if (mr3Var.g < 4) {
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
            if (i == i4 && z5i.b(' ', str, i2 + i4, length) == length) {
                return new yk2(-1, -1, true);
            }
        }
        return yk2.a(mr3Var.b);
    }
}
