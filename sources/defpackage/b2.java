package defpackage;
public abstract class b2 extends n76 implements v03, q13 {
    public final i13 d;

    public b2(i13 i13Var, boolean z) {
        super(z);
        y((z66) i13Var.get(bt7.b));
        this.d = i13Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof ot2) {
            ot2 ot2Var = (ot2) obj;
            Throwable th = ot2Var.a;
            if (ey.a.getIntVolatile(ot2Var, ot2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(t13 t13Var, b2 b2Var, l05 l05Var) {
        int ordinal = t13Var.ordinal();
        fsc fscVar = fsc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            i13 i13Var = this.d;
                            Object c = r3e.c(i13Var, null);
                            oqc.a(2, l05Var);
                            Object invoke = l05Var.invoke(b2Var, this);
                            r3e.a(i13Var, c);
                            if (invoke != r13.a) {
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
                wbf.a(((jh0) l05Var).create(b2Var, this)).resumeWith(fscVar);
                return;
            }
            return;
        }
        try {
            hd8.b(wbf.a(((jh0) l05Var).create(b2Var, this)), fscVar);
        } finally {
            resumeWith(new cu9(th));
        }
    }

    @Override
    public final i13 c() {
        return this.d;
    }

    @Override
    public final i13 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = du9.a(obj);
        if (a != null) {
            obj = new ot2(a, false);
        }
        Object C = C(obj);
        if (C == q0e.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(pt2 pt2Var) {
        c1f.a(this.d, pt2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
