package defpackage;

import java.util.regex.Pattern;
public abstract class iw5 {
    public bs6 a;
    public up6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        bs6 bs6Var = this.a;
        bs6Var.g = this.d;
        String c = bs6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public up6 b() {
        String a = a(dc0.e);
        if (a != null) {
            String l = zu2.l(1, 1, a);
            qs5 qs5Var = new qs5("mailto:".concat(l), null, (byte) 1);
            qs5Var.b(new yub(l));
            return qs5Var;
        }
        String a2 = a(dc0.f);
        if (a2 == null) {
            return null;
        }
        String l2 = zu2.l(1, 1, a2);
        qs5 qs5Var2 = new qs5(l2, null, (byte) 1);
        qs5Var2.b(new yub(l2));
        return qs5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        bs6 bs6Var = this.a;
        bs6Var.g = this.d;
        bs6Var.c(bs6.k);
        this.d = this.a.g;
    }

    public final yub e(String str) {
        this.a.getClass();
        return new yub(str);
    }
}
