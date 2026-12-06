package defpackage;
public final class vd4 extends y1 {
    public final ud4 a;
    public String b;
    public final StringBuilder c;

    public vd4(char c, int i, int i2) {
        ?? pn6Var = new pn6();
        this.a = pn6Var;
        this.c = new StringBuilder();
        pn6Var.g = c;
        pn6Var.h = i;
        pn6Var.i = i2;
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
        String a = a74.a(this.b.trim());
        ud4 ud4Var = this.a;
        ud4Var.j = a;
        ud4Var.k = this.c.toString();
    }

    @Override
    public final ll0 e() {
        return this.a;
    }

    @Override
    public final lm2 h(tr3 tr3Var) {
        int i = tr3Var.e;
        int i2 = tr3Var.b;
        String str = tr3Var.a;
        int i3 = tr3Var.g;
        ud4 ud4Var = this.a;
        if (i3 < 4) {
            char c = ud4Var.g;
            int i4 = ud4Var.h;
            int b = z3f.b(c, str, i, str.length()) - i;
            if (b >= i4 && z3f.c(i + b, str.length(), str) == str.length()) {
                return new lm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = ud4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return lm2.a(i2);
    }
}
