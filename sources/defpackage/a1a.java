package defpackage;
public abstract class a1a {
    public final tq7 a;
    public final int b;
    public final jm7 c;
    public boolean d;

    public a1a(dt4 dt4Var, tq7 tq7Var) {
        this.a = tq7Var;
        this.c = dt4Var.m;
        this.b = t0i.b(dt4Var.t);
    }

    public static String i(dt4 dt4Var, dv5 dv5Var) {
        String str = dt4Var.t;
        wn2 wn2Var = dt4Var.L;
        str.getClass();
        boolean m = sm7.m(str);
        ?? wu5Var = new wu5(4);
        wu5Var.f(str);
        if (m) {
            wu5Var.c("video/hevc");
            wu5Var.c("video/avc");
        }
        wu5Var.g(dv5Var);
        dv5 c = wu5Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (dv5Var.contains(str2)) {
                if (m && wn2.h(wn2Var)) {
                    if (!u64.f(str2, wn2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!u64.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract hd5 j(jy3 jy3Var, dt4 dt4Var, int i);

    public abstract wb3 k();

    public abstract dt4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
