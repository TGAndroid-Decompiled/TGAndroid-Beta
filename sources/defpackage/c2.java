package defpackage;
public abstract class c2 extends vy5 implements dy2, yy2 {
    public final qy2 d;

    public c2(qy2 qy2Var, boolean z) {
        super(z);
        y((hy5) qy2Var.get(qi5.c));
        this.d = qy2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof br2) {
            br2 br2Var = (br2) obj;
            Throwable th = br2Var.a;
            if (dx.a.getIntVolatile(br2Var, br2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(bz2 bz2Var, c2 c2Var, hu4 hu4Var) {
        int ordinal = bz2Var.ordinal();
        jec jecVar = jec.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            qy2 qy2Var = this.d;
                            Object c = wnd.c(qy2Var, null);
                            ucc.a(2, hu4Var);
                            Object invoke = hu4Var.invoke(c2Var, this);
                            wnd.a(qy2Var, c);
                            if (invoke != zy2.a) {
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
                sve.a(((ag0) hu4Var).create(c2Var, this)).resumeWith(jecVar);
                return;
            }
            return;
        }
        try {
            ucc.c(sve.a(((ag0) hu4Var).create(c2Var, this)), jecVar);
        } finally {
            resumeWith(new bj9(th));
        }
    }

    @Override
    public final qy2 c() {
        return this.d;
    }

    @Override
    public final qy2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = cj9.a(obj);
        if (a != null) {
            obj = new br2(a, false);
        }
        Object C = C(obj);
        if (C == vkd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(cr2 cr2Var) {
        ake.a(this.d, cr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
