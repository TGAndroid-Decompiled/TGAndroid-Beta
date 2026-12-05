package defpackage;
public abstract class ire {
    public static final void a(wb1 wb1Var, wy2 wy2Var, boolean z) {
        Object g;
        ngc ngcVar;
        Object r = wb1Var.r();
        Throwable f = wb1Var.f(r);
        if (f != null) {
            g = new xk9(f);
        } else {
            g = wb1Var.g(r);
        }
        if (z) {
            wy2Var.getClass();
            ar3 ar3Var = (ar3) wy2Var;
            xy2 xy2Var = ar3Var.e;
            Object obj = ar3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = mqd.c(context, obj);
            if (c != mqd.a) {
                ngcVar = dme.c(xy2Var, context, c);
            } else {
                ngcVar = null;
            }
            try {
                xy2Var.resumeWith(g);
                if (ngcVar != null && !ngcVar.S()) {
                    return;
                }
                mqd.a(context, c);
                return;
            } catch (Throwable th) {
                if (ngcVar == null || ngcVar.S()) {
                    mqd.a(context, c);
                }
                throw th;
            }
        }
        wy2Var.resumeWith(g);
    }
}
