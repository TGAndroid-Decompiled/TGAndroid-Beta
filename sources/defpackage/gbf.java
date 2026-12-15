package defpackage;
public abstract class gbf {
    public static final Object a(long j, ew4 ew4Var, qz2 qz2Var) {
        Object js2Var;
        Object C;
        if (j > 0) {
            n2c n2cVar = new n2c(j, qz2Var);
            i1f.c(n2cVar, true, new cs3(yse.b(n2cVar.e.getContext()).a(n2cVar.f, n2cVar, n2cVar.d)));
            try {
                ohc.a(2, ew4Var);
                js2Var = ew4Var.invoke(n2cVar, n2cVar);
            } catch (Throwable th) {
                js2Var = new js2(th, false);
            }
            Object obj = m03.a;
            if (js2Var != obj && (C = n2cVar.C(js2Var)) != upd.b) {
                if (C instanceof js2) {
                    Throwable th2 = ((js2) C).a;
                    if ((th2 instanceof m2c) && ((m2c) th2).a == n2cVar) {
                        if (js2Var instanceof js2) {
                            throw ((js2) js2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    js2Var = upd.a(C);
                }
                return js2Var;
            }
            return obj;
        }
        throw new m2c("Timed out immediately", null);
    }
}
