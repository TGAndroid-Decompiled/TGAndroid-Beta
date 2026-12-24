package defpackage;
public final class gj4 extends x1 {
    public final fj4 a;
    public String b;
    public final StringBuilder c;

    public gj4(char c, int i, int i2) {
        ?? lw6Var = new lw6();
        this.a = lw6Var;
        this.c = new StringBuilder();
        lw6Var.g = c;
        lw6Var.h = i;
        lw6Var.i = i2;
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
        String a = wb4.a(this.b.trim());
        fj4 fj4Var = this.a;
        fj4Var.j = a;
        fj4Var.k = this.c.toString();
    }

    @Override
    public final in0 e() {
        return this.a;
    }

    @Override
    public final hp2 h(iw3 iw3Var) {
        int i = iw3Var.e;
        int i2 = iw3Var.b;
        String str = iw3Var.a;
        int i3 = iw3Var.g;
        fj4 fj4Var = this.a;
        if (i3 < 4) {
            char c = fj4Var.g;
            int i4 = fj4Var.h;
            int b = ckf.b(c, str, i, str.length()) - i;
            if (b >= i4 && ckf.c(i + b, str.length(), str) == str.length()) {
                return new hp2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = fj4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return hp2.a(i2);
    }
}
