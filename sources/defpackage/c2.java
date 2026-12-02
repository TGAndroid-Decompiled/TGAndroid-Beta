package defpackage;
public abstract class c2 extends pz5 implements wy2, rz2 {
    public final jz2 d;

    public c2(jz2 jz2Var, boolean z) {
        super(z);
        y((bz5) jz2Var.get(kj5.c));
        this.d = jz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof or2) {
            or2 or2Var = (or2) obj;
            Throwable th = or2Var.a;
            if (qx.a.getIntVolatile(or2Var, or2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(uz2 uz2Var, c2 c2Var, av4 av4Var) {
        int ordinal = uz2Var.ordinal();
        gfc gfcVar = gfc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            jz2 jz2Var = this.d;
                            Object c = xod.c(jz2Var, null);
                            rdc.a(2, av4Var);
                            Object invoke = av4Var.invoke(c2Var, this);
                            xod.a(jz2Var, c);
                            if (invoke != sz2.a) {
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
                rwe.a(((ng0) av4Var).create(c2Var, this)).resumeWith(gfcVar);
                return;
            }
            return;
        }
        try {
            rdc.c(rwe.a(((ng0) av4Var).create(c2Var, this)), gfcVar);
        } finally {
            resumeWith(new rj9(th));
        }
    }

    @Override
    public final jz2 c() {
        return this.d;
    }

    @Override
    public final jz2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = sj9.a(obj);
        if (a != null) {
            obj = new or2(a, false);
        }
        Object C = C(obj);
        if (C == wld.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(pr2 pr2Var) {
        ale.a(this.d, pr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
