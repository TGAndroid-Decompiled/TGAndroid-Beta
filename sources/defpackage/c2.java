package defpackage;
public abstract class c2 extends oz5 implements wy2, rz2 {
    public final jz2 d;

    public c2(jz2 jz2Var, boolean z) {
        super(z);
        y((az5) jz2Var.get(jj5.c));
        this.d = jz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof or2) {
            or2 or2Var = (or2) obj;
            Throwable th = or2Var.a;
            if (qx.a.getIntVolatile(or2Var, or2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(uz2 uz2Var, c2 c2Var, zu4 zu4Var) {
        int ordinal = uz2Var.ordinal();
        ffc ffcVar = ffc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            jz2 jz2Var = this.d;
                            Object c = wod.c(jz2Var, null);
                            qdc.a(2, zu4Var);
                            Object invoke = zu4Var.invoke(c2Var, this);
                            wod.a(jz2Var, c);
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
                qwe.a(((ng0) zu4Var).create(c2Var, this)).resumeWith(ffcVar);
                return;
            }
            return;
        }
        try {
            qdc.c(qwe.a(((ng0) zu4Var).create(c2Var, this)), ffcVar);
        } finally {
            resumeWith(new qj9(th));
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
        Throwable a = rj9.a(obj);
        if (a != null) {
            obj = new or2(a, false);
        }
        Object C = C(obj);
        if (C == vld.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(pr2 pr2Var) {
        zke.a(this.d, pr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
