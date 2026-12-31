package defpackage;
public final class ed4 extends x1 {
    public final dd4 a;
    public String b;
    public final StringBuilder c;

    public ed4(char c, int i, int i2) {
        ?? an6Var = new an6();
        this.a = an6Var;
        this.c = new StringBuilder();
        an6Var.g = c;
        an6Var.h = i;
        an6Var.i = i2;
    }

    @Override
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override
    public final void d() {
        String a = a64.a(this.b.trim());
        dd4 dd4Var = this.a;
        dd4Var.j = a;
        dd4Var.k = this.c.toString();
    }

    @Override
    public final cm0 e() {
        return this.a;
    }

    @Override
    public final yk2 h(mr3 mr3Var) {
        int i = mr3Var.e;
        int i2 = mr3Var.b;
        String str = mr3Var.a;
        int i3 = mr3Var.g;
        dd4 dd4Var = this.a;
        if (i3 < 4) {
            char c = dd4Var.g;
            int i4 = dd4Var.h;
            int b = z5i.b(c, str, i, str.length()) - i;
            if (b >= i4 && z5i.c(i + b, str.length(), str) == str.length()) {
                return new yk2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = dd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return yk2.a(i2);
    }
}
