package defpackage;
public final class mc4 extends y1 {
    public final lc4 a;
    public String b;
    public final StringBuilder c;

    public mc4(char c, int i, int i2) {
        ?? em6Var = new em6();
        this.a = em6Var;
        this.c = new StringBuilder();
        em6Var.g = c;
        em6Var.h = i;
        em6Var.i = i2;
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
        String a = b64.a(this.b.trim());
        lc4 lc4Var = this.a;
        lc4Var.j = a;
        lc4Var.k = this.c.toString();
    }

    @Override
    public final sk0 e() {
        return this.a;
    }

    @Override
    public final tl2 h(tq3 tq3Var) {
        int i = tq3Var.e;
        int i2 = tq3Var.b;
        String str = tq3Var.a;
        int i3 = tq3Var.g;
        lc4 lc4Var = this.a;
        if (i3 < 4) {
            char c = lc4Var.g;
            int i4 = lc4Var.h;
            int b = c1f.b(c, str, i, str.length()) - i;
            if (b >= i4 && c1f.c(i + b, str.length(), str) == str.length()) {
                return new tl2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = lc4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return tl2.a(i2);
    }
}
