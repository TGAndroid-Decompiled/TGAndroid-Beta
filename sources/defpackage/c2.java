package defpackage;
public abstract class c2 extends f26 implements qz2, l03 {
    public final d03 d;

    public c2(d03 d03Var, boolean z) {
        super(z);
        y((r16) d03Var.get(zl5.c));
        this.d = d03Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof js2) {
            js2 js2Var = (js2) obj;
            Throwable th = js2Var.a;
            if (cy.a.getIntVolatile(js2Var, js2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(o03 o03Var, c2 c2Var, gw4 gw4Var) {
        int ordinal = o03Var.ordinal();
        mjc mjcVar = mjc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            d03 d03Var = this.d;
                            Object c = etd.c(d03Var, null);
                            vhc.a(2, gw4Var);
                            Object invoke = gw4Var.invoke(c2Var, this);
                            etd.a(d03Var, c);
                            if (invoke != m03.a) {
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
                d1f.a(((yg0) gw4Var).create(c2Var, this)).resumeWith(mjcVar);
                return;
            }
            return;
        }
        try {
            vhc.c(d1f.a(((yg0) gw4Var).create(c2Var, this)), mjcVar);
        } finally {
            resumeWith(new an9(th));
        }
    }

    @Override
    public final d03 c() {
        return this.d;
    }

    @Override
    public final d03 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = cn9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        Object C = C(obj);
        if (C == eqd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(ks2 ks2Var) {
        qpe.a(this.d, ks2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
