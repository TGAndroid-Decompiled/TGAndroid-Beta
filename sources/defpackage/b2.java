package defpackage;
public abstract class b2 extends v26 implements uy2, pz2 {
    public final hz2 d;

    public b2(hz2 hz2Var, boolean z) {
        super(z);
        y((h26) hz2Var.get(gn7.b));
        this.d = hz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof ur2) {
            ur2 ur2Var = (ur2) obj;
            Throwable th = ur2Var.a;
            if (ny.a.getIntVolatile(ur2Var, ur2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(sz2 sz2Var, b2 b2Var, kx4 kx4Var) {
        int ordinal = sz2Var.ordinal();
        j4f j4fVar = j4f.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            hz2 hz2Var = this.d;
                            Object c = wfg.c(hz2Var, null);
                            s2f.a(2, kx4Var);
                            Object invoke = kx4Var.invoke(b2Var, this);
                            wfg.a(hz2Var, c);
                            if (invoke != qz2.a) {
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
                dph.a(((oh0) kx4Var).create(b2Var, this)).resumeWith(j4fVar);
                return;
            }
            return;
        }
        try {
            l1g.a(dph.a(((oh0) kx4Var).create(b2Var, this)), j4fVar);
        } finally {
            resumeWith(new im9(th));
        }
    }

    @Override
    public final hz2 c() {
        return this.d;
    }

    @Override
    public final hz2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = jm9.a(obj);
        if (a != null) {
            obj = new ur2(a, false);
        }
        Object C = C(obj);
        if (C == ycg.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(vr2 vr2Var) {
        veh.a(this.d, vr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
