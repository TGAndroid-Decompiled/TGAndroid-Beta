package defpackage;
public abstract class b2 extends v86 implements x13, s23 {
    public final k23 d;

    public b2(k23 k23Var, boolean z) {
        super(z);
        y((h86) k23Var.get(nu7.b));
        this.d = k23Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof ru2) {
            ru2 ru2Var = (ru2) obj;
            Throwable th = ru2Var.a;
            if (ez.a.getIntVolatile(ru2Var, ru2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(v23 v23Var, b2 b2Var, q15 q15Var) {
        int ordinal = v23Var.ordinal();
        nuc nucVar = nuc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            k23 k23Var = this.d;
                            Object c = g6e.c(k23Var, null);
                            wsc.a(2, q15Var);
                            Object invoke = q15Var.invoke(b2Var, this);
                            g6e.a(k23Var, c);
                            if (invoke != t23.a) {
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
                jef.a(((ki0) q15Var).create(b2Var, this)).resumeWith(nucVar);
                return;
            }
            return;
        }
        try {
            we8.b(jef.a(((ki0) q15Var).create(b2Var, this)), nucVar);
        } finally {
            resumeWith(new tv9(th));
        }
    }

    @Override
    public final k23 c() {
        return this.d;
    }

    @Override
    public final k23 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = uv9.a(obj);
        if (a != null) {
            obj = new ru2(a, false);
        }
        Object C = C(obj);
        if (C == e3e.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(su2 su2Var) {
        q3f.a(this.d, su2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
