package defpackage;
public abstract class duh {
    public static final void a(xb1 xb1Var, hx2 hx2Var, boolean z) {
        Object g;
        wff wffVar;
        Object r = xb1Var.r();
        Throwable f = xb1Var.f(r);
        if (f != null) {
            g = new oi9(f);
        } else {
            g = xb1Var.g(r);
        }
        if (z) {
            hx2Var.getClass();
            yq3 yq3Var = (yq3) hx2Var;
            ix2 ix2Var = yq3Var.e;
            Object obj = yq3Var.h;
            ux2 context = ix2Var.getContext();
            Object c = hrg.c(context, obj);
            if (c != hrg.a) {
                wffVar = sqh.c(ix2Var, context, c);
            } else {
                wffVar = null;
            }
            try {
                ix2Var.resumeWith(g);
                if (wffVar != null && !wffVar.S()) {
                    return;
                }
                hrg.a(context, c);
                return;
            } catch (Throwable th) {
                if (wffVar == null || wffVar.S()) {
                    hrg.a(context, c);
                }
                throw th;
            }
        }
        hx2Var.resumeWith(g);
    }
}
