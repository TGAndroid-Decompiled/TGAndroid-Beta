package defpackage;
public abstract class sle {
    public static final void a(xa1 xa1Var, ix2 ix2Var, boolean z) {
        Object g;
        pbc pbcVar;
        Object r = xa1Var.r();
        Throwable f = xa1Var.f(r);
        if (f != null) {
            g = new qg9(f);
        } else {
            g = xa1Var.g(r);
        }
        if (z) {
            ix2Var.getClass();
            ip3 ip3Var = (ip3) ix2Var;
            jx2 jx2Var = ip3Var.e;
            Object obj = ip3Var.h;
            vx2 context = jx2Var.getContext();
            Object c = ukd.c(context, obj);
            if (c != ukd.a) {
                pbcVar = d7e.c(jx2Var, context, c);
            } else {
                pbcVar = null;
            }
            try {
                jx2Var.resumeWith(g);
                if (pbcVar != null && !pbcVar.S()) {
                    return;
                }
                ukd.a(context, c);
                return;
            } catch (Throwable th) {
                if (pbcVar == null || pbcVar.S()) {
                    ukd.a(context, c);
                }
                throw th;
            }
        }
        ix2Var.resumeWith(g);
    }
}
