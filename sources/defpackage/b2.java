package defpackage;
public abstract class b2 extends lz5 implements hx2, cy2 {
    public final ux2 d;

    public b2(ux2 ux2Var, boolean z) {
        super(z);
        y((xy5) ux2Var.get(fk7.c));
        this.d = ux2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof fq2) {
            fq2 fq2Var = (fq2) obj;
            Throwable th = fq2Var.a;
            if (jy.a.getIntVolatile(fq2Var, fq2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(fy2 fy2Var, b2 b2Var, vu4 vu4Var) {
        int ordinal = fy2Var.ordinal();
        fgf fgfVar = fgf.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            ux2 ux2Var = this.d;
                            Object c = hrg.c(ux2Var, null);
                            pef.a(2, vu4Var);
                            Object invoke = vu4Var.invoke(b2Var, this);
                            hrg.a(ux2Var, c);
                            if (invoke != dy2.a) {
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
                c1i.a(((ih0) vu4Var).create(b2Var, this)).resumeWith(fgfVar);
                return;
            }
            return;
        }
        try {
            pef.c(c1i.a(((ih0) vu4Var).create(b2Var, this)), fgfVar);
        } finally {
            resumeWith(new oi9(th));
        }
    }

    @Override
    public final ux2 c() {
        return this.d;
    }

    @Override
    public final ux2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = pi9.a(obj);
        if (a != null) {
            obj = new fq2(a, false);
        }
        Object C = C(obj);
        if (C == hog.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(gq2 gq2Var) {
        wqh.a(this.d, gq2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
