package defpackage;
public abstract class j6f {
    public static final void a(xd1 xd1Var, v13 v13Var, boolean z) {
        Object g;
        vsc vscVar;
        Object r = xd1Var.r();
        Throwable f = xd1Var.f(r);
        if (f != null) {
            g = new tu9(f);
        } else {
            g = xd1Var.g(r);
        }
        if (z) {
            v13Var.getClass();
            sv3 sv3Var = (sv3) v13Var;
            w13 w13Var = sv3Var.e;
            Object obj = sv3Var.h;
            i23 context = w13Var.getContext();
            Object c = y4e.c(context, obj);
            if (c != y4e.a) {
                vscVar = w1f.c(w13Var, context, c);
            } else {
                vscVar = null;
            }
            try {
                w13Var.resumeWith(g);
                if (vscVar != null && !vscVar.S()) {
                    return;
                }
                y4e.a(context, c);
                return;
            } catch (Throwable th) {
                if (vscVar == null || vscVar.S()) {
                    y4e.a(context, c);
                }
                throw th;
            }
        }
        v13Var.resumeWith(g);
    }
}
