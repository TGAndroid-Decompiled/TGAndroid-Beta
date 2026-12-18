package defpackage;
public abstract class b5f {
    public static final void a(ad1 ad1Var, v03 v03Var, boolean z) {
        Object g;
        wrc wrcVar;
        Object r = ad1Var.r();
        Throwable f = ad1Var.f(r);
        if (f != null) {
            g = new cu9(f);
        } else {
            g = ad1Var.g(r);
        }
        if (z) {
            v03Var.getClass();
            nu3 nu3Var = (nu3) v03Var;
            w03 w03Var = nu3Var.e;
            Object obj = nu3Var.h;
            i13 context = w03Var.getContext();
            Object c = r3e.c(context, obj);
            if (c != r3e.a) {
                wrcVar = l0f.c(w03Var, context, c);
            } else {
                wrcVar = null;
            }
            try {
                w03Var.resumeWith(g);
                if (wrcVar != null && !wrcVar.S()) {
                    return;
                }
                r3e.a(context, c);
                return;
            } catch (Throwable th) {
                if (wrcVar == null || wrcVar.S()) {
                    r3e.a(context, c);
                }
                throw th;
            }
        }
        v03Var.resumeWith(g);
    }
}
