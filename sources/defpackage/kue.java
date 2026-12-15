package defpackage;
public abstract class kue {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object g;
        hjc hjcVar;
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        if (f != null) {
            g = new dn9(f);
        } else {
            g = jc1Var.g(r);
        }
        if (z) {
            qz2Var.getClass();
            yr3 yr3Var = (yr3) qz2Var;
            rz2 rz2Var = yr3Var.e;
            Object obj = yr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = itd.c(context, obj);
            if (c != itd.a) {
                hjcVar = hpe.c(rz2Var, context, c);
            } else {
                hjcVar = null;
            }
            try {
                rz2Var.resumeWith(g);
                if (hjcVar != null && !hjcVar.S()) {
                    return;
                }
                itd.a(context, c);
                return;
            } catch (Throwable th) {
                if (hjcVar == null || hjcVar.S()) {
                    itd.a(context, c);
                }
                throw th;
            }
        }
        qz2Var.resumeWith(g);
    }
}
