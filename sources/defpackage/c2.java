package defpackage;
public abstract class c2 extends f06 implements bz2, wz2 {
    public final oz2 d;

    public c2(oz2 oz2Var, boolean z) {
        super(z);
        y((rz5) oz2Var.get(zj5.c));
        this.d = oz2Var.plus(this);
    }

    @Override
    public String D() {
        return super.D();
    }

    @Override
    public final void G(Object obj) {
        boolean z;
        if (obj instanceof tr2) {
            tr2 tr2Var = (tr2) obj;
            Throwable th = tr2Var.a;
            if (wx.a.getIntVolatile(tr2Var, tr2.b) != 0) {
                z = true;
            } else {
                z = false;
            }
            P(th, z);
            return;
        }
        Q(obj);
    }

    public final void R(zz2 zz2Var, c2 c2Var, ov4 ov4Var) {
        int ordinal = zz2Var.ordinal();
        chc chcVar = chc.a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            oz2 oz2Var = this.d;
                            Object c = qqd.c(oz2Var, null);
                            nfc.a(2, ov4Var);
                            Object invoke = ov4Var.invoke(c2Var, this);
                            qqd.a(oz2Var, c);
                            if (invoke != xz2.a) {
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
                lye.a(((tg0) ov4Var).create(c2Var, this)).resumeWith(chcVar);
                return;
            }
            return;
        }
        try {
            nfc.c(lye.a(((tg0) ov4Var).create(c2Var, this)), chcVar);
        } finally {
            resumeWith(new il9(th));
        }
    }

    @Override
    public final oz2 c() {
        return this.d;
    }

    @Override
    public final oz2 getContext() {
        return this.d;
    }

    @Override
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = jl9.a(obj);
        if (a != null) {
            obj = new tr2(a, false);
        }
        Object C = C(obj);
        if (C == qnd.b) {
            return;
        }
        g(C);
    }

    @Override
    public final void x(ur2 ur2Var) {
        ume.a(this.d, ur2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
