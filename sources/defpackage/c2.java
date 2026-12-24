package defpackage;
public abstract class c2 extends t26 implements nz2, i03 {
    public final a03 d;

    public c2(a03 a03Var, boolean z) {
        super(z);
        y((f26) a03Var.get(nm5.c));
        this.d = a03Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof hs2) {
            hs2 hs2Var = (hs2) obj;
            Throwable th = hs2Var.a;
            if (cy.a.getIntVolatile(hs2Var, hs2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(l03 l03Var, c2 c2Var, ow4 ow4Var) {
        int ordinal = l03Var.ordinal();
        emc emcVar = emc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            a03 a03Var = this.d;
                            Object c = qwd.c(a03Var, null);
                            nkc.a(2, ow4Var);
                            Object invoke = ow4Var.invoke(c2Var, this);
                            qwd.a(a03Var, c);
                            if (invoke != j03.a) {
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
                l4f.a(((yg0) ow4Var).create(c2Var, this)).resumeWith(emcVar);
                return;
            }
            return;
        }
        try {
            k88.b(l4f.a(((yg0) ow4Var).create(c2Var, this)), emcVar);
        } finally {
            resumeWith(new ap9(th));
        }
    }

    @Override
    public final a03 c() {
        return this.d;
    }

    @Override
    public final a03 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = bp9.a(obj);
        if (a != null) {
            obj = new hs2(a, false);
        }
        Object C = C(obj);
        if (C == ltd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(is2 is2Var) {
        pse.a(this.d, is2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
