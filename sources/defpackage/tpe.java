package defpackage;
public abstract class tpe {
    public static final void a(vb1 vb1Var, wy2 wy2Var, boolean z) {
        Object g;
        yec yecVar;
        Object r = vb1Var.r();
        Throwable f = vb1Var.f(r);
        if (f != null) {
            g = new rj9(f);
        } else {
            g = vb1Var.g(r);
        }
        if (z) {
            wy2Var.getClass();
            zq3 zq3Var = (zq3) wy2Var;
            xy2 xy2Var = zq3Var.e;
            Object obj = zq3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = xod.c(context, obj);
            if (c != xod.a) {
                yecVar = pke.c(xy2Var, context, c);
            } else {
                yecVar = null;
            }
            try {
                xy2Var.resumeWith(g);
                if (yecVar != null && !yecVar.S()) {
                    return;
                }
                xod.a(context, c);
                return;
            } catch (Throwable th) {
                if (yecVar == null || yecVar.S()) {
                    xod.a(context, c);
                }
                throw th;
            }
        }
        wy2Var.resumeWith(g);
    }
}
