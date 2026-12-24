package defpackage;
public abstract class mxe {
    public static final void a(gc1 gc1Var, nz2 nz2Var, boolean z) {
        Object g;
        vlc vlcVar;
        Object r = gc1Var.r();
        Throwable f = gc1Var.f(r);
        if (f != null) {
            g = new ap9(f);
        } else {
            g = gc1Var.g(r);
        }
        if (z) {
            nz2Var.getClass();
            bs3 bs3Var = (bs3) nz2Var;
            oz2 oz2Var = bs3Var.e;
            Object obj = bs3Var.h;
            a03 context = oz2Var.getContext();
            Object c = qwd.c(context, obj);
            if (c != qwd.a) {
                vlcVar = ese.c(oz2Var, context, c);
            } else {
                vlcVar = null;
            }
            try {
                oz2Var.resumeWith(g);
                if (vlcVar != null && !vlcVar.S()) {
                    return;
                }
                qwd.a(context, c);
                return;
            } catch (Throwable th) {
                if (vlcVar == null || vlcVar.S()) {
                    qwd.a(context, c);
                }
                throw th;
            }
        }
        nz2Var.resumeWith(g);
    }
}
