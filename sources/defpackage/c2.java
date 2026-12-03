package defpackage;
public abstract class c2 extends qz5 implements xy2, sz2 {
    public final kz2 d;

    public c2(kz2 kz2Var, boolean z) {
        super(z);
        y((cz5) kz2Var.get(lj5.c));
        this.d = kz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof pr2) {
            pr2 pr2Var = (pr2) obj;
            Throwable th = pr2Var.a;
            if (rx.a.getIntVolatile(pr2Var, pr2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(vz2 vz2Var, c2 c2Var, bv4 bv4Var) {
        int ordinal = vz2Var.ordinal();
        gfc gfcVar = gfc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            kz2 kz2Var = this.d;
                            Object c = wod.c(kz2Var, null);
                            rdc.a(2, bv4Var);
                            Object invoke = bv4Var.invoke(c2Var, this);
                            wod.a(kz2Var, c);
                            if (invoke != tz2.a) {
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
                qwe.a(((og0) bv4Var).create(c2Var, this)).resumeWith(gfcVar);
                return;
            }
            return;
        }
        try {
            rdc.c(qwe.a(((og0) bv4Var).create(c2Var, this)), gfcVar);
        } finally {
            resumeWith(new rj9(th));
        }
    }

    @Override
    public final kz2 c() {
        return this.d;
    }

    @Override
    public final kz2 getContext() {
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
            obj = new pr2(a, false);
        }
        Object C = C(obj);
        if (C == vld.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(qr2 qr2Var) {
        zke.a(this.d, qr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
