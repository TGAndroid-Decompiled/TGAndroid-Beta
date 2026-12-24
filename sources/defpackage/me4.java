package defpackage;
public final class me4 extends y1 {
    public final le4 a;
    public String b;
    public final StringBuilder c;

    public me4(char c, int i, int i2) {
        ?? jq6Var = new jq6();
        this.a = jq6Var;
        this.c = new StringBuilder();
        jq6Var.g = c;
        jq6Var.h = i;
        jq6Var.i = i2;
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
        String a = r74.a(this.b.trim());
        le4 le4Var = this.a;
        le4Var.j = a;
        le4Var.k = this.c.toString();
    }

    @Override
    public final ql0 e() {
        return this.a;
    }

    @Override
    public final an2 h(ps3 ps3Var) {
        int i = ps3Var.e;
        int i2 = ps3Var.b;
        String str = ps3Var.a;
        int i3 = ps3Var.g;
        le4 le4Var = this.a;
        if (i3 < 4) {
            char c = le4Var.g;
            int i4 = le4Var.h;
            int b = z9f.b(c, str, i, str.length()) - i;
            if (b >= i4 && z9f.c(i + b, str.length(), str) == str.length()) {
                return new an2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = le4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return an2.a(i2);
    }
}
