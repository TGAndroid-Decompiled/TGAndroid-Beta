package defpackage;
public abstract class gse {
    public static final void a(gc1 gc1Var, gz2 gz2Var, boolean z) {
        Object g;
        ohc ohcVar;
        Object r = gc1Var.r();
        Throwable f = gc1Var.f(r);
        if (f != null) {
            g = new cm9(f);
        } else {
            g = gc1Var.g(r);
        }
        if (z) {
            gz2Var.getClass();
            ir3 ir3Var = (ir3) gz2Var;
            hz2 hz2Var = ir3Var.e;
            Object obj = ir3Var.h;
            tz2 context = hz2Var.getContext();
            Object c = jrd.c(context, obj);
            if (c != jrd.a) {
                ohcVar = cne.c(hz2Var, context, c);
            } else {
                ohcVar = null;
            }
            try {
                hz2Var.resumeWith(g);
                if (ohcVar != null && !ohcVar.S()) {
                    return;
                }
                jrd.a(context, c);
                return;
            } catch (Throwable th) {
                if (ohcVar == null || ohcVar.S()) {
                    jrd.a(context, c);
                }
                throw th;
            }
        }
        gz2Var.resumeWith(g);
    }
}
