package defpackage;
public abstract class c2 extends j16 implements gz2, b03 {
    public final tz2 d;

    public c2(tz2 tz2Var, boolean z) {
        super(z);
        y((v06) tz2Var.get(dl5.c));
        this.d = tz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof yr2) {
            yr2 yr2Var = (yr2) obj;
            Throwable th = yr2Var.a;
            if (cy.a.getIntVolatile(yr2Var, yr2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(e03 e03Var, c2 c2Var, tv4 tv4Var) {
        int ordinal = e03Var.ordinal();
        whc whcVar = whc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            tz2 tz2Var = this.d;
                            Object c = jrd.c(tz2Var, null);
                            hgc.a(2, tv4Var);
                            Object invoke = tv4Var.invoke(c2Var, this);
                            jrd.a(tz2Var, c);
                            if (invoke != c03.a) {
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
                ize.a(((yg0) tv4Var).create(c2Var, this)).resumeWith(whcVar);
                return;
            }
            return;
        }
        try {
            hgc.c(ize.a(((yg0) tv4Var).create(c2Var, this)), whcVar);
        } finally {
            resumeWith(new cm9(th));
        }
    }

    @Override
    public final tz2 c() {
        return this.d;
    }

    @Override
    public final tz2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = dm9.a(obj);
        if (a != null) {
            obj = new yr2(a, false);
        }
        Object C = C(obj);
        if (C == jod.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(zr2 zr2Var) {
        nne.a(this.d, zr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
