package defpackage;
public abstract class o7f {
    public static final void a(zd1 zd1Var, x13 x13Var, boolean z) {
        Object g;
        euc eucVar;
        Object r = zd1Var.r();
        Throwable f = zd1Var.f(r);
        if (f != null) {
            g = new tv9(f);
        } else {
            g = zd1Var.g(r);
        }
        if (z) {
            x13Var.getClass();
            uv3 uv3Var = (uv3) x13Var;
            y13 y13Var = uv3Var.e;
            Object obj = uv3Var.h;
            k23 context = y13Var.getContext();
            Object c = g6e.c(context, obj);
            if (c != g6e.a) {
                eucVar = z2f.c(y13Var, context, c);
            } else {
                eucVar = null;
            }
            try {
                y13Var.resumeWith(g);
                if (eucVar != null && !eucVar.S()) {
                    return;
                }
                g6e.a(context, c);
                return;
            } catch (Throwable th) {
                if (eucVar == null || eucVar.S()) {
                    g6e.a(context, c);
                }
                throw th;
            }
        }
        x13Var.resumeWith(g);
    }
}
