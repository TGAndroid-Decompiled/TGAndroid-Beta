package defpackage;
public final class lb4 extends y1 {
    public final kb4 a;
    public String b;
    public final StringBuilder c;

    public lb4(char c, int i, int i2) {
        ?? dk6Var = new dk6();
        this.a = dk6Var;
        this.c = new StringBuilder();
        dk6Var.g = c;
        dk6Var.h = i;
        dk6Var.i = i2;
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
        String a = d54.a(this.b.trim());
        kb4 kb4Var = this.a;
        kb4Var.j = a;
        kb4Var.k = this.c.toString();
    }

    @Override
    public final hk0 e() {
        return this.a;
    }

    @Override
    public final zk2 h(wp3 wp3Var) {
        int i = wp3Var.e;
        int i2 = wp3Var.b;
        String str = wp3Var.a;
        int i3 = wp3Var.g;
        kb4 kb4Var = this.a;
        if (i3 < 4) {
            char c = kb4Var.g;
            int i4 = kb4Var.h;
            int b = eye.b(c, str, i, str.length()) - i;
            if (b >= i4 && eye.c(i + b, str.length(), str) == str.length()) {
                return new zk2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = kb4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return zk2.a(i2);
    }
}
