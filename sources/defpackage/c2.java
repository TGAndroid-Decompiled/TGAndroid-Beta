package defpackage;
public abstract class c2 extends ox5 implements fy2, az2 {
    public final sy2 d;

    public c2(sy2 sy2Var, boolean z) {
        super(z);
        y((ax5) sy2Var.get(jh5.c));
        this.d = sy2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof er2) {
            er2 er2Var = (er2) obj;
            Throwable th = er2Var.a;
            if (fy.a.getIntVolatile(er2Var, er2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(dz2 dz2Var, c2 c2Var, kt4 kt4Var) {
        int ordinal = dz2Var.ordinal();
        icc iccVar = icc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            sy2 sy2Var = this.d;
                            Object c = lld.c(sy2Var, null);
                            tac.a(2, kt4Var);
                            Object invoke = kt4Var.invoke(c2Var, this);
                            lld.a(sy2Var, c);
                            if (invoke != bz2.a) {
                                resumeWith(invoke);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            return;
                        }
                    }
                    throw new RuntimeException();
                }
                hte.a(((qg0) kt4Var).create(c2Var, this)).resumeWith(iccVar);
                return;
            }
            return;
        }
        try {
            tac.c(hte.a(((qg0) kt4Var).create(c2Var, this)), iccVar);
        } finally {
            resumeWith(new ah9(th));
        }
    }

    @Override
    public final sy2 c() {
        return this.d;
    }

    @Override
    public final sy2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = bh9.a(obj);
        if (a != null) {
            obj = new er2(a, false);
        }
        Object C = C(obj);
        if (C == mid.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(fr2 fr2Var) {
        hhe.a(this.d, fr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
