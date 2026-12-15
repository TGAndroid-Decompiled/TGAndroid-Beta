package defpackage;
public final class me4 extends y1 {
    public final le4 a;
    public String b;
    public final StringBuilder c;

    public me4(char c, int i, int i2) {
        ?? pp6Var = new pp6();
        this.a = pp6Var;
        this.c = new StringBuilder();
        pp6Var.g = c;
        pp6Var.h = i;
        pp6Var.i = i2;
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
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final cn2 h(js3 js3Var) {
        int i = js3Var.e;
        int i2 = js3Var.b;
        String str = js3Var.a;
        int i3 = js3Var.g;
        le4 le4Var = this.a;
        if (i3 < 4) {
            char c = le4Var.g;
            int i4 = le4Var.h;
            int b = h6f.b(c, str, i, str.length()) - i;
            if (b >= i4 && h6f.c(i + b, str.length(), str) == str.length()) {
                return new cn2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = le4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return cn2.a(i2);
    }
}
