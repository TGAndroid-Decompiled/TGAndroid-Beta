package defpackage;
public abstract class j9a {
    public final qw7 a;
    public final int b;
    public final es7 c;
    public boolean d;

    public j9a(ew4 ew4Var, qw7 qw7Var) {
        this.a = qw7Var;
        this.c = ew4Var.m;
        this.b = xnf.b(ew4Var.t);
    }

    public static String i(ew4 ew4Var, uz5 uz5Var) {
        String str = ew4Var.t;
        rp2 rp2Var = ew4Var.L;
        str.getClass();
        boolean m = ns7.m(str);
        ?? nz5Var = new nz5(4);
        nz5Var.f(str);
        if (m) {
            nz5Var.c("video/hevc");
            nz5Var.c("video/avc");
        }
        nz5Var.g(uz5Var);
        uz5 f = nz5Var.h().f();
        for (int i = 0; i < f.size(); i++) {
            String str2 = (String) f.get(i);
            if (uz5Var.contains(str2)) {
                if (m && rp2.h(rp2Var)) {
                    if (!j94.f(str2, rp2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!j94.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract ng5 j(j04 j04Var, ew4 ew4Var, int i);

    public abstract xd3 k();

    public abstract ew4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
