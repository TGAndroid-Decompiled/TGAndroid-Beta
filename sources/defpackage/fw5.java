package defpackage;

import java.util.regex.Pattern;
public abstract class fw5 {
    public yr6 a;
    public rp6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        yr6 yr6Var = this.a;
        yr6Var.g = this.d;
        String c = yr6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public rp6 b() {
        String a = a(dc0.e);
        if (a != null) {
            String l = zu2.l(1, 1, a);
            ns5 ns5Var = new ns5("mailto:".concat(l), null, (byte) 1);
            ns5Var.b(new uub(l));
            return ns5Var;
        }
        String a2 = a(dc0.f);
        if (a2 == null) {
            return null;
        }
        String l2 = zu2.l(1, 1, a2);
        ns5 ns5Var2 = new ns5(l2, null, (byte) 1);
        ns5Var2.b(new uub(l2));
        return ns5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        yr6 yr6Var = this.a;
        yr6Var.g = this.d;
        yr6Var.c(yr6.k);
        this.d = this.a.g;
    }

    public final uub e(String str) {
        this.a.getClass();
        return new uub(str);
    }
}
