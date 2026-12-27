package defpackage;
public abstract class b2 extends n86 implements p13, k23 {
    public final c23 d;

    public b2(c23 c23Var, boolean z) {
        super(z);
        y((z76) c23Var.get(ju7.b));
        this.d = c23Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof ju2) {
            ju2 ju2Var = (ju2) obj;
            Throwable th = ju2Var.a;
            if (cz.a.getIntVolatile(ju2Var, ju2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(n23 n23Var, b2 b2Var, k15 k15Var) {
        int ordinal = n23Var.ordinal();
        rde rdeVar = rde.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            c23 c23Var = this.d;
                            Object c = opf.c(c23Var, null);
                            ace.a(2, k15Var);
                            Object invoke = k15Var.invoke(b2Var, this);
                            opf.a(c23Var, c);
                            if (invoke != l23.a) {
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
                uxg.a(((hi0) k15Var).create(b2Var, this)).resumeWith(rdeVar);
                return;
            }
            return;
        }
        try {
            ace.c(uxg.a(((hi0) k15Var).create(b2Var, this)), rdeVar);
        } finally {
            resumeWith(new ov9(th));
        }
    }

    @Override
    public final c23 c() {
        return this.d;
    }

    @Override
    public final c23 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = pv9.a(obj);
        if (a != null) {
            obj = new ju2(a, false);
        }
        Object C = C(obj);
        if (C == mmf.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(ku2 ku2Var) {
        bng.a(this.d, ku2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
