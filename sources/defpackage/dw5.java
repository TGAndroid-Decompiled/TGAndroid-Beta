package defpackage;

import java.util.regex.Pattern;
public abstract class dw5 {
    public wr6 a;
    public pp6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        wr6 wr6Var = this.a;
        wr6Var.g = this.d;
        String c = wr6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public pp6 b() {
        String a = a(dc0.e);
        if (a != null) {
            String l = zu2.l(1, 1, a);
            ls5 ls5Var = new ls5("mailto:".concat(l), null, (byte) 1);
            ls5Var.b(new nub(l));
            return ls5Var;
        }
        String a2 = a(dc0.f);
        if (a2 == null) {
            return null;
        }
        String l2 = zu2.l(1, 1, a2);
        ls5 ls5Var2 = new ls5(l2, null, (byte) 1);
        ls5Var2.b(new nub(l2));
        return ls5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        wr6 wr6Var = this.a;
        wr6Var.g = this.d;
        wr6Var.c(wr6.k);
        this.d = this.a.g;
    }

    public final nub e(String str) {
        this.a.getClass();
        return new nub(str);
    }
}
