package defpackage;
public abstract class c2 extends a06 implements wy2, rz2 {
    public final jz2 d;

    public c2(jz2 jz2Var, boolean z) {
        super(z);
        y((mz5) jz2Var.get(tj5.c));
        this.d = jz2Var.plus(this);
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

    public final void R(uz2 uz2Var, c2 c2Var, jv4 jv4Var) {
        int ordinal = uz2Var.ordinal();
        vgc vgcVar = vgc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            jz2 jz2Var = this.d;
                            Object c = mqd.c(jz2Var, null);
                            gfc.a(2, jv4Var);
                            Object invoke = jv4Var.invoke(c2Var, this);
                            mqd.a(jz2Var, c);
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
                hye.a(((og0) jv4Var).create(c2Var, this)).resumeWith(vgcVar);
                return;
            }
            return;
        }
        try {
            gfc.c(hye.a(((og0) jv4Var).create(c2Var, this)), vgcVar);
        } finally {
            resumeWith(new xk9(th));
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
        Throwable a = yk9.a(obj);
        if (a != null) {
            obj = new pr2(a, false);
        }
        Object C = C(obj);
        if (C == lnd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(qr2 qr2Var) {
        ome.a(this.d, qr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
