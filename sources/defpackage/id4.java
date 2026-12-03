package defpackage;
public final class id4 extends y1 {
    public final hd4 a;
    public String b;
    public final StringBuilder c;

    public id4(char c, int i, int i2) {
        ?? zm6Var = new zm6();
        this.a = zm6Var;
        this.c = new StringBuilder();
        zm6Var.g = c;
        zm6Var.h = i;
        zm6Var.i = i2;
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
        String a = x64.a(this.b.trim());
        hd4 hd4Var = this.a;
        hd4Var.j = a;
        hd4Var.k = this.c.toString();
    }

    @Override
    public final fl0 e() {
        return this.a;
    }

    @Override
    public final im2 h(or3 or3Var) {
        int i = or3Var.e;
        int i2 = or3Var.b;
        String str = or3Var.a;
        int i3 = or3Var.g;
        hd4 hd4Var = this.a;
        if (i3 < 4) {
            char c = hd4Var.g;
            int i4 = hd4Var.h;
            int b = z1f.b(c, str, i, str.length()) - i;
            if (b >= i4 && z1f.c(i + b, str.length(), str) == str.length()) {
                return new im2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = hd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return im2.a(i2);
    }
}
