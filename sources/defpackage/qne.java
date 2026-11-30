package defpackage;
public abstract class qne {
    public static final void a(xa1 xa1Var, kx2 kx2Var, boolean z) {
        Object g;
        wcc wccVar;
        Object r = xa1Var.r();
        Throwable f = xa1Var.f(r);
        if (f != null) {
            g = new xh9(f);
        } else {
            g = xa1Var.g(r);
        }
        if (z) {
            kx2Var.getClass();
            lp3 lp3Var = (lp3) kx2Var;
            lx2 lx2Var = lp3Var.e;
            Object obj = lp3Var.h;
            xx2 context = lx2Var.getContext();
            Object c = smd.c(context, obj);
            if (c != smd.a) {
                wccVar = iie.c(lx2Var, context, c);
            } else {
                wccVar = null;
            }
            try {
                lx2Var.resumeWith(g);
                if (wccVar != null && !wccVar.S()) {
                    return;
                }
                smd.a(context, c);
                return;
            } catch (Throwable th) {
                if (wccVar == null || wccVar.S()) {
                    smd.a(context, c);
                }
                throw th;
            }
        }
        kx2Var.resumeWith(g);
    }
}
