package defpackage;

import java.util.regex.Pattern;
public abstract class iv5 {
    public cr6 a;
    public uo6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        cr6 cr6Var = this.a;
        cr6Var.g = this.d;
        String c = cr6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public uo6 b() {
        String a = a(cc0.e);
        if (a != null) {
            String m = ku2.m(1, 1, a);
            qr5 qr5Var = new qr5("mailto:".concat(m), null, (byte) 1);
            qr5Var.b(new zsb(m));
            return qr5Var;
        }
        String a2 = a(cc0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = ku2.m(1, 1, a2);
        qr5 qr5Var2 = new qr5(m2, null, (byte) 1);
        qr5Var2.b(new zsb(m2));
        return qr5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        cr6 cr6Var = this.a;
        cr6Var.g = this.d;
        cr6Var.c(cr6.k);
        this.d = this.a.g;
    }

    public final zsb e(String str) {
        this.a.getClass();
        return new zsb(str);
    }
}
