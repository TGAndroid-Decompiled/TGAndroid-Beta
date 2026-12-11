package defpackage;
public abstract class c2 extends h16 implements dz2, yz2 {
    public final qz2 d;

    public c2(qz2 qz2Var, boolean z) {
        super(z);
        y((t06) qz2Var.get(cl5.c));
        this.d = qz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof xr2) {
            xr2 xr2Var = (xr2) obj;
            Throwable th = xr2Var.a;
            if (ay.a.getIntVolatile(xr2Var, xr2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(b03 b03Var, c2 c2Var, rv4 rv4Var) {
        int ordinal = b03Var.ordinal();
        mhc mhcVar = mhc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            qz2 qz2Var = this.d;
                            Object c = crd.c(qz2Var, null);
                            vfc.a(2, rv4Var);
                            Object invoke = rv4Var.invoke(c2Var, this);
                            crd.a(qz2Var, c);
                            if (invoke != zz2.a) {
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
                zye.a(((yg0) rv4Var).create(c2Var, this)).resumeWith(mhcVar);
                return;
            }
            return;
        }
        try {
            vfc.c(zye.a(((yg0) rv4Var).create(c2Var, this)), mhcVar);
        } finally {
            resumeWith(new ul9(th));
        }
    }

    @Override
    public final qz2 c() {
        return this.d;
    }

    @Override
    public final qz2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = vl9.a(obj);
        if (a != null) {
            obj = new xr2(a, false);
        }
        Object C = C(obj);
        if (C == cod.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(yr2 yr2Var) {
        fne.a(this.d, yr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
