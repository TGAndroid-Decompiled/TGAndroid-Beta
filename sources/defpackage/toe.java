package defpackage;
public abstract class toe {
    public static final void a(jb1 jb1Var, dy2 dy2Var, boolean z) {
        Object g;
        bec becVar;
        Object r = jb1Var.r();
        Throwable f = jb1Var.f(r);
        if (f != null) {
            g = new bj9(f);
        } else {
            g = jb1Var.g(r);
        }
        if (z) {
            dy2Var.getClass();
            fq3 fq3Var = (fq3) dy2Var;
            ey2 ey2Var = fq3Var.e;
            Object obj = fq3Var.h;
            qy2 context = ey2Var.getContext();
            Object c = wnd.c(context, obj);
            if (c != wnd.a) {
                becVar = pje.c(ey2Var, context, c);
            } else {
                becVar = null;
            }
            try {
                ey2Var.resumeWith(g);
                if (becVar != null && !becVar.S()) {
                    return;
                }
                wnd.a(context, c);
                return;
            } catch (Throwable th) {
                if (becVar == null || becVar.S()) {
                    wnd.a(context, c);
                }
                throw th;
            }
        }
        dy2Var.resumeWith(g);
    }
}
