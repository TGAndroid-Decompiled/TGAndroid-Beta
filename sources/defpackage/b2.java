package defpackage;
public abstract class b2 extends s86 implements v13, q23 {
    public final i23 d;

    public b2(i23 i23Var, boolean z) {
        super(z);
        y((e86) i23Var.get(zt7.b));
        this.d = i23Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof pu2) {
            pu2 pu2Var = (pu2) obj;
            Throwable th = pu2Var.a;
            if (ez.a.getIntVolatile(pu2Var, pu2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(t23 t23Var, b2 b2Var, o15 o15Var) {
        int ordinal = t23Var.ordinal();
        etc etcVar = etc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            i23 i23Var = this.d;
                            Object c = y4e.c(i23Var, null);
                            nrc.a(2, o15Var);
                            Object invoke = o15Var.invoke(b2Var, this);
                            y4e.a(i23Var, c);
                            if (invoke != r23.a) {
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
                fdf.a(((ki0) o15Var).create(b2Var, this)).resumeWith(etcVar);
                return;
            }
            return;
        }
        try {
            nrc.c(fdf.a(((ki0) o15Var).create(b2Var, this)), etcVar);
        } finally {
            resumeWith(new tu9(th));
        }
    }

    @Override
    public final i23 c() {
        return this.d;
    }

    @Override
    public final i23 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = uu9.a(obj);
        if (a != null) {
            obj = new pu2(a, false);
        }
        Object C = C(obj);
        if (C == w1e.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(qu2 qu2Var) {
        m2f.a(this.d, qu2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
