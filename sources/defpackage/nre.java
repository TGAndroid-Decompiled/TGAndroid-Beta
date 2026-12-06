package defpackage;
public abstract class nre {
    public static final void a(bc1 bc1Var, bz2 bz2Var, boolean z) {
        Object g;
        ugc ugcVar;
        Object r = bc1Var.r();
        Throwable f = bc1Var.f(r);
        if (f != null) {
            g = new il9(f);
        } else {
            g = bc1Var.g(r);
        }
        if (z) {
            bz2Var.getClass();
            fr3 fr3Var = (fr3) bz2Var;
            cz2 cz2Var = fr3Var.e;
            Object obj = fr3Var.h;
            oz2 context = cz2Var.getContext();
            Object c = qqd.c(context, obj);
            if (c != qqd.a) {
                ugcVar = jme.c(cz2Var, context, c);
            } else {
                ugcVar = null;
            }
            try {
                cz2Var.resumeWith(g);
                if (ugcVar != null && !ugcVar.S()) {
                    return;
                }
                qqd.a(context, c);
                return;
            } catch (Throwable th) {
                if (ugcVar == null || ugcVar.S()) {
                    qqd.a(context, c);
                }
                throw th;
            }
        }
        bz2Var.resumeWith(g);
    }
}
