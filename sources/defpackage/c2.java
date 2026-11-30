package defpackage;
public abstract class c2 extends wx5 implements kx2, fy2 {
    public final xx2 d;

    public c2(xx2 xx2Var, boolean z) {
        super(z);
        y((ix5) xx2Var.get(sh5.c));
        this.d = xx2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof iq2) {
            iq2 iq2Var = (iq2) obj;
            Throwable th = iq2Var.a;
            if (ex.a.getIntVolatile(iq2Var, iq2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(iy2 iy2Var, c2 c2Var, kt4 kt4Var) {
        int ordinal = iy2Var.ordinal();
        edc edcVar = edc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            xx2 xx2Var = this.d;
                            Object c = smd.c(xx2Var, null);
                            pbc.a(2, kt4Var);
                            Object invoke = kt4Var.invoke(c2Var, this);
                            smd.a(xx2Var, c);
                            if (invoke != gy2.a) {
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
                pue.a(((qf0) kt4Var).create(c2Var, this)).resumeWith(edcVar);
                return;
            }
            return;
        }
        try {
            pbc.c(pue.a(((qf0) kt4Var).create(c2Var, this)), edcVar);
        } finally {
            resumeWith(new xh9(th));
        }
    }

    @Override
    public final xx2 c() {
        return this.d;
    }

    @Override
    public final xx2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = yh9.a(obj);
        if (a != null) {
            obj = new iq2(a, false);
        }
        Object C = C(obj);
        if (C == sjd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(jq2 jq2Var) {
        tie.a(this.d, jq2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
