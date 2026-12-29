package defpackage;
public abstract class olh {
    public static final void a(mc1 mc1Var, wy2 wy2Var, boolean z) {
        Object g;
        r7f r7fVar;
        Object r = mc1Var.r();
        Throwable f = mc1Var.f(r);
        if (f != null) {
            g = new bo9(f);
        } else {
            g = mc1Var.g(r);
        }
        if (z) {
            wy2Var.getClass();
            os3 os3Var = (os3) wy2Var;
            xy2 xy2Var = os3Var.e;
            Object obj = os3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = ojg.c(context, obj);
            if (c != ojg.a) {
                r7fVar = qhh.c(xy2Var, context, c);
            } else {
                r7fVar = null;
            }
            try {
                xy2Var.resumeWith(g);
                if (r7fVar != null && !r7fVar.S()) {
                    return;
                }
                ojg.a(context, c);
                return;
            } catch (Throwable th) {
                if (r7fVar == null || r7fVar.S()) {
                    ojg.a(context, c);
                }
                throw th;
            }
        }
        wy2Var.resumeWith(g);
    }
}
