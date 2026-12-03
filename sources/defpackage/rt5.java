package defpackage;

import java.util.regex.Pattern;
public abstract class rt5 {
    public gp6 a;
    public zm6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        gp6 gp6Var = this.a;
        gp6Var.g = this.d;
        String c = gp6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public zm6 b() {
        String a = a(sb0.e);
        if (a != null) {
            String m = zt2.m(1, 1, a);
            zp5 zp5Var = new zp5("mailto:".concat(m), null, (byte) 1);
            zp5Var.b(new oqb(m));
            return zp5Var;
        }
        String a2 = a(sb0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = zt2.m(1, 1, a2);
        zp5 zp5Var2 = new zp5(m2, null, (byte) 1);
        zp5Var2.b(new oqb(m2));
        return zp5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        gp6 gp6Var = this.a;
        gp6Var.g = this.d;
        gp6Var.c(gp6.k);
        this.d = this.a.g;
    }

    public final oqb e(String str) {
        this.a.getClass();
        return new oqb(str);
    }
}
