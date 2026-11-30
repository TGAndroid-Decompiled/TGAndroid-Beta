package defpackage;
public abstract class c2 extends tw5 implements ix2, dy2 {
    public final vx2 d;

    public c2(vx2 vx2Var, boolean z) {
        super(z);
        y((fw5) vx2Var.get(og5.c));
        this.d = vx2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof hq2) {
            hq2 hq2Var = (hq2) obj;
            Throwable th = hq2Var.a;
            if (ex.a.getIntVolatile(hq2Var, hq2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(gy2 gy2Var, c2 c2Var, ft4 ft4Var) {
        int ordinal = gy2Var.ordinal();
        xbc xbcVar = xbc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            vx2 vx2Var = this.d;
                            Object c = ukd.c(vx2Var, null);
                            iac.a(2, ft4Var);
                            Object invoke = ft4Var.invoke(c2Var, this);
                            ukd.a(vx2Var, c);
                            if (invoke != ey2.a) {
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
                use.a(((qf0) ft4Var).create(c2Var, this)).resumeWith(xbcVar);
                return;
            }
            return;
        }
        try {
            iac.c(use.a(((qf0) ft4Var).create(c2Var, this)), xbcVar);
        } finally {
            resumeWith(new qg9(th));
        }
    }

    @Override
    public final vx2 c() {
        return this.d;
    }

    @Override
    public final vx2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = rg9.a(obj);
        if (a != null) {
            obj = new hq2(a, false);
        }
        Object C = C(obj);
        if (C == vhd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(iq2 iq2Var) {
        pge.a(this.d, iq2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
