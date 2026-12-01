package defpackage;
public abstract class qoe {
    public static final void a(jb1 jb1Var, dy2 dy2Var, boolean z) {
        Object g;
        ydc ydcVar;
        Object r = jb1Var.r();
        Throwable f = jb1Var.f(r);
        if (f != null) {
            g = new yi9(f);
        } else {
            g = jb1Var.g(r);
        }
        if (z) {
            dy2Var.getClass();
            eq3 eq3Var = (eq3) dy2Var;
            ey2 ey2Var = eq3Var.e;
            Object obj = eq3Var.h;
            qy2 context = ey2Var.getContext();
            Object c = tnd.c(context, obj);
            if (c != tnd.a) {
                ydcVar = mje.c(ey2Var, context, c);
            } else {
                ydcVar = null;
            }
            try {
                ey2Var.resumeWith(g);
                if (ydcVar != null && !ydcVar.S()) {
                    return;
                }
                tnd.a(context, c);
                return;
            } catch (Throwable th) {
                if (ydcVar == null || ydcVar.S()) {
                    tnd.a(context, c);
                }
                throw th;
            }
        }
        dy2Var.resumeWith(g);
    }
}
