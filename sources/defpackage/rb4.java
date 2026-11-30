package defpackage;
public final class rb4 extends y1 {
    public final qb4 a;
    public String b;
    public final StringBuilder c;

    public rb4(char c, int i, int i2) {
        ?? hl6Var = new hl6();
        this.a = hl6Var;
        this.c = new StringBuilder();
        hl6Var.g = c;
        hl6Var.h = i;
        hl6Var.i = i2;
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
        String a = g54.a(this.b.trim());
        qb4 qb4Var = this.a;
        qb4Var.j = a;
        qb4Var.k = this.c.toString();
    }

    @Override
    public final hk0 e() {
        return this.a;
    }

    @Override
    public final al2 h(zp3 zp3Var) {
        int i = zp3Var.e;
        int i2 = zp3Var.b;
        String str = zp3Var.a;
        int i3 = zp3Var.g;
        qb4 qb4Var = this.a;
        if (i3 < 4) {
            char c = qb4Var.g;
            int i4 = qb4Var.h;
            int b = yze.b(c, str, i, str.length()) - i;
            if (b >= i4 && yze.c(i + b, str.length(), str) == str.length()) {
                return new al2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = qb4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return al2.a(i2);
    }
}
