package defpackage;
public abstract class paa {
    public final xx7 a;
    public final int b;
    public final mt7 c;
    public boolean d;

    public paa(cx4 cx4Var, xx7 xx7Var) {
        this.a = xx7Var;
        this.c = cx4Var.m;
        this.b = x9h.b(cx4Var.t);
    }

    public static String i(cx4 cx4Var, t06 t06Var) {
        String str = cx4Var.t;
        lq2 lq2Var = cx4Var.L;
        str.getClass();
        boolean m = vt7.m(str);
        ?? m06Var = new m06(4);
        m06Var.f(str);
        if (m) {
            m06Var.c("video/hevc");
            m06Var.c("video/avc");
        }
        m06Var.g(t06Var);
        t06 c = m06Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (t06Var.contains(str2)) {
                if (m && lq2.h(lq2Var)) {
                    if (!ka4.f(str2, lq2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!ka4.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract lh5 j(l14 l14Var, cx4 cx4Var, int i);

    public abstract te3 k();

    public abstract cx4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
