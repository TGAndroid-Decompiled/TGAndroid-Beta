package defpackage;
public abstract class fme {
    public static final void a(xb1 xb1Var, fy2 fy2Var, boolean z) {
        Object g;
        acc accVar;
        Object r = xb1Var.r();
        Throwable f = xb1Var.f(r);
        if (f != null) {
            g = new ah9(f);
        } else {
            g = xb1Var.g(r);
        }
        if (z) {
            fy2Var.getClass();
            fq3 fq3Var = (fq3) fy2Var;
            gy2 gy2Var = fq3Var.e;
            Object obj = fq3Var.h;
            sy2 context = gy2Var.getContext();
            Object c = lld.c(context, obj);
            if (c != lld.a) {
                accVar = wge.c(gy2Var, context, c);
            } else {
                accVar = null;
            }
            try {
                gy2Var.resumeWith(g);
                if (accVar != null && !accVar.S()) {
                    return;
                }
                lld.a(context, c);
                return;
            } catch (Throwable th) {
                if (accVar == null || accVar.S()) {
                    lld.a(context, c);
                }
                throw th;
            }
        }
        fy2Var.resumeWith(g);
    }
}
