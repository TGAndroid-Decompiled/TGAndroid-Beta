package defpackage;
public final class sb4 extends y1 {
    public final rb4 a;
    public String b;
    public final StringBuilder c;

    public sb4(char c, int i, int i2) {
        ?? yk6Var = new yk6();
        this.a = yk6Var;
        this.c = new StringBuilder();
        yk6Var.g = c;
        yk6Var.h = i;
        yk6Var.i = i2;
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
        String a = z54.a(this.b.trim());
        rb4 rb4Var = this.a;
        rb4Var.j = a;
        rb4Var.k = this.c.toString();
    }

    @Override
    public final hl0 e() {
        return this.a;
    }

    @Override
    public final xl2 h(tq3 tq3Var) {
        int i = tq3Var.e;
        int i2 = tq3Var.b;
        String str = tq3Var.a;
        int i3 = tq3Var.g;
        rb4 rb4Var = this.a;
        if (i3 < 4) {
            char c = rb4Var.g;
            int i4 = rb4Var.h;
            int b = qye.b(c, str, i, str.length()) - i;
            if (b >= i4 && qye.c(i + b, str.length(), str) == str.length()) {
                return new xl2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = rb4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return xl2.a(i2);
    }
}
