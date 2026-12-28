package defpackage;
public final class gf4 extends x1 {
    public final ff4 a;
    public String b;
    public final StringBuilder c;

    public gf4(char c, int i, int i2) {
        ?? wp6Var = new wp6();
        this.a = wp6Var;
        this.c = new StringBuilder();
        wp6Var.g = c;
        wp6Var.h = i;
        wp6Var.i = i2;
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
        String a = a84.a(this.b.trim());
        ff4 ff4Var = this.a;
        ff4Var.j = a;
        ff4Var.k = this.c.toString();
    }

    @Override
    public final im0 e() {
        return this.a;
    }

    @Override
    public final km2 h(bt3 bt3Var) {
        int i = bt3Var.e;
        int i2 = bt3Var.b;
        String str = bt3Var.a;
        int i3 = bt3Var.g;
        ff4 ff4Var = this.a;
        if (i3 < 4) {
            char c = ff4Var.g;
            int i4 = ff4Var.h;
            int b = juh.b(c, str, i, str.length()) - i;
            if (b >= i4 && juh.c(i + b, str.length(), str) == str.length()) {
                return new km2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = ff4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return km2.a(i2);
    }
}
