package defpackage;
public abstract class m9f {
    public static final Object a(long j, rv4 rv4Var, dz2 dz2Var) {
        Object xr2Var;
        Object C;
        if (j > 0) {
            w0c w0cVar = new w0c(j, dz2Var);
            nze.c(w0cVar, true, new or3(ere.b(w0cVar.e.getContext()).a(w0cVar.f, w0cVar, w0cVar.d)));
            try {
                vfc.a(2, rv4Var);
                xr2Var = rv4Var.invoke(w0cVar, w0cVar);
            } catch (Throwable th) {
                xr2Var = new xr2(th, false);
            }
            Object obj = zz2.a;
            if (xr2Var != obj && (C = w0cVar.C(xr2Var)) != cod.b) {
                if (C instanceof xr2) {
                    Throwable th2 = ((xr2) C).a;
                    if ((th2 instanceof v0c) && ((v0c) th2).a == w0cVar) {
                        if (xr2Var instanceof xr2) {
                            throw ((xr2) xr2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    xr2Var = cod.a(C);
                }
                return xr2Var;
            }
            return obj;
        }
        throw new v0c("Timed out immediately", null);
    }
}
