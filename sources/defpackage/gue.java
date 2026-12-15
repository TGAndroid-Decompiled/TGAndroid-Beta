package defpackage;
public abstract class gue {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object g;
        djc djcVar;
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        if (f != null) {
            g = new an9(f);
        } else {
            g = jc1Var.g(r);
        }
        if (z) {
            qz2Var.getClass();
            xr3 xr3Var = (xr3) qz2Var;
            rz2 rz2Var = xr3Var.e;
            Object obj = xr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = etd.c(context, obj);
            if (c != etd.a) {
                djcVar = dpe.c(rz2Var, context, c);
            } else {
                djcVar = null;
            }
            try {
                rz2Var.resumeWith(g);
                if (djcVar != null && !djcVar.S()) {
                    return;
                }
                etd.a(context, c);
                return;
            } catch (Throwable th) {
                if (djcVar == null || djcVar.S()) {
                    etd.a(context, c);
                }
                throw th;
            }
        }
        qz2Var.resumeWith(g);
    }
}
