package defpackage;
public abstract class vhh {
    public static final void a(lc1 lc1Var, uy2 uy2Var, boolean z) {
        Object g;
        a4f a4fVar;
        Object r = lc1Var.r();
        Throwable f = lc1Var.f(r);
        if (f != null) {
            g = new im9(f);
        } else {
            g = lc1Var.g(r);
        }
        if (z) {
            uy2Var.getClass();
            ns3 ns3Var = (ns3) uy2Var;
            vy2 vy2Var = ns3Var.e;
            Object obj = ns3Var.h;
            hz2 context = vy2Var.getContext();
            Object c = wfg.c(context, obj);
            if (c != wfg.a) {
                a4fVar = xdh.c(vy2Var, context, c);
            } else {
                a4fVar = null;
            }
            try {
                vy2Var.resumeWith(g);
                if (a4fVar != null && !a4fVar.S()) {
                    return;
                }
                wfg.a(context, c);
                return;
            } catch (Throwable th) {
                if (a4fVar == null || a4fVar.S()) {
                    wfg.a(context, c);
                }
                throw th;
            }
        }
        uy2Var.resumeWith(g);
    }
}
