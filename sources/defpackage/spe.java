package defpackage;
public abstract class spe {
    public static final void a(vb1 vb1Var, wy2 wy2Var, boolean z) {
        Object g;
        xec xecVar;
        Object r = vb1Var.r();
        Throwable f = vb1Var.f(r);
        if (f != null) {
            g = new qj9(f);
        } else {
            g = vb1Var.g(r);
        }
        if (z) {
            wy2Var.getClass();
            zq3 zq3Var = (zq3) wy2Var;
            xy2 xy2Var = zq3Var.e;
            Object obj = zq3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = wod.c(context, obj);
            if (c != wod.a) {
                xecVar = oke.c(xy2Var, context, c);
            } else {
                xecVar = null;
            }
            try {
                xy2Var.resumeWith(g);
                if (xecVar != null && !xecVar.S()) {
                    return;
                }
                wod.a(context, c);
                return;
            } catch (Throwable th) {
                if (xecVar == null || xecVar.S()) {
                    wod.a(context, c);
                }
                throw th;
            }
        }
        wy2Var.resumeWith(g);
    }
}
