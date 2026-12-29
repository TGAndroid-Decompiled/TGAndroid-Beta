package defpackage;
public abstract class b2 extends w26 implements wy2, rz2 {
    public final jz2 d;

    public b2(jz2 jz2Var, boolean z) {
        super(z);
        y((i26) jz2Var.get(lo7.b));
        this.d = jz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof vr2) {
            vr2 vr2Var = (vr2) obj;
            Throwable th = vr2Var.a;
            if (ny.a.getIntVolatile(vr2Var, vr2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(uz2 uz2Var, b2 b2Var, lx4 lx4Var) {
        int ordinal = uz2Var.ordinal();
        a8f a8fVar = a8f.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            jz2 jz2Var = this.d;
                            Object c = ojg.c(jz2Var, null);
                            k6f.a(2, lx4Var);
                            Object invoke = lx4Var.invoke(b2Var, this);
                            ojg.a(jz2Var, c);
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
                ish.a(((oh0) lx4Var).create(b2Var, this)).resumeWith(a8fVar);
                return;
            }
            return;
        }
        try {
            k6f.c(ish.a(((oh0) lx4Var).create(b2Var, this)), a8fVar);
        } finally {
            resumeWith(new bo9(th));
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
        Throwable a = co9.a(obj);
        if (a != null) {
            obj = new vr2(a, false);
        }
        Object C = C(obj);
        if (C == ogg.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(wr2 wr2Var) {
        iih.a(this.d, wr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
