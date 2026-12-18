package defpackage;
public final class ci4 extends x1 {
    public final bi4 a;
    public String b;
    public final StringBuilder c;

    public ci4(char c, int i, int i2) {
        ?? bv6Var = new bv6();
        this.a = bv6Var;
        this.c = new StringBuilder();
        bv6Var.g = c;
        bv6Var.h = i;
        bv6Var.i = i2;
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
        String a = pa4.a(this.b.trim());
        bi4 bi4Var = this.a;
        bi4Var.j = a;
        bi4Var.k = this.c.toString();
    }

    @Override
    public final hm0 e() {
        return this.a;
    }

    @Override
    public final fo2 h(bv3 bv3Var) {
        int i = bv3Var.e;
        int i2 = bv3Var.b;
        String str = bv3Var.a;
        int i3 = bv3Var.g;
        bi4 bi4Var = this.a;
        if (i3 < 4) {
            char c = bi4Var.g;
            int i4 = bi4Var.h;
            int b = phf.b(c, str, i, str.length()) - i;
            if (b >= i4 && phf.c(i + b, str.length(), str) == str.length()) {
                return new fo2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = bi4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return fo2.a(i2);
    }
}
