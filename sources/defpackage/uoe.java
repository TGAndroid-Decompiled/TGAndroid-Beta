package defpackage;
public abstract class uoe {
    public static final void a(jb1 jb1Var, dy2 dy2Var, boolean z) {
        Object g;
        dec decVar;
        Object r = jb1Var.r();
        Throwable f = jb1Var.f(r);
        if (f != null) {
            g = new bj9(f);
        } else {
            g = jb1Var.g(r);
        }
        if (z) {
            dy2Var.getClass();
            eq3 eq3Var = (eq3) dy2Var;
            ey2 ey2Var = eq3Var.e;
            Object obj = eq3Var.h;
            qy2 context = ey2Var.getContext();
            Object c = xnd.c(context, obj);
            if (c != xnd.a) {
                decVar = qje.c(ey2Var, context, c);
            } else {
                decVar = null;
            }
            try {
                ey2Var.resumeWith(g);
                if (decVar != null && !decVar.S()) {
                    return;
                }
                xnd.a(context, c);
                return;
            } catch (Throwable th) {
                if (decVar == null || decVar.S()) {
                    xnd.a(context, c);
                }
                throw th;
            }
        }
        dy2Var.resumeWith(g);
    }
}
