package defpackage;
public abstract class iue {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object g;
        fjc fjcVar;
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        if (f != null) {
            g = new bn9(f);
        } else {
            g = jc1Var.g(r);
        }
        if (z) {
            qz2Var.getClass();
            yr3 yr3Var = (yr3) qz2Var;
            rz2 rz2Var = yr3Var.e;
            Object obj = yr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = gtd.c(context, obj);
            if (c != gtd.a) {
                fjcVar = fpe.c(rz2Var, context, c);
            } else {
                fjcVar = null;
            }
            try {
                rz2Var.resumeWith(g);
                if (fjcVar != null && !fjcVar.S()) {
                    return;
                }
                gtd.a(context, c);
                return;
            } catch (Throwable th) {
                if (fjcVar == null || fjcVar.S()) {
                    gtd.a(context, c);
                }
                throw th;
            }
        }
        qz2Var.resumeWith(g);
    }
}
