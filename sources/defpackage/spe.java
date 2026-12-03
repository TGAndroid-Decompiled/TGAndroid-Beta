package defpackage;
public abstract class spe {
    public static final void a(wb1 wb1Var, xy2 xy2Var, boolean z) {
        Object g;
        yec yecVar;
        Object r = wb1Var.r();
        Throwable f = wb1Var.f(r);
        if (f != null) {
            g = new rj9(f);
        } else {
            g = wb1Var.g(r);
        }
        if (z) {
            xy2Var.getClass();
            ar3 ar3Var = (ar3) xy2Var;
            yy2 yy2Var = ar3Var.e;
            Object obj = ar3Var.h;
            kz2 context = yy2Var.getContext();
            Object c = wod.c(context, obj);
            if (c != wod.a) {
                yecVar = oke.c(yy2Var, context, c);
            } else {
                yecVar = null;
            }
            try {
                yy2Var.resumeWith(g);
                if (yecVar != null && !yecVar.S()) {
                    return;
                }
                wod.a(context, c);
                return;
            } catch (Throwable th) {
                if (yecVar == null || yecVar.S()) {
                    wod.a(context, c);
                }
                throw th;
            }
        }
        xy2Var.resumeWith(g);
    }
}
