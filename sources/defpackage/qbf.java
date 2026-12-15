package defpackage;
public abstract class qbf {
    public static final Object a(long j, gw4 gw4Var, qz2 qz2Var) {
        Object js2Var;
        Object C;
        if (j > 0) {
            v2c v2cVar = new v2c(j, qz2Var);
            s1f.c(v2cVar, true, new es3(ite.b(v2cVar.e.getContext()).a(v2cVar.f, v2cVar, v2cVar.d)));
            try {
                vhc.a(2, gw4Var);
                js2Var = gw4Var.invoke(v2cVar, v2cVar);
            } catch (Throwable th) {
                js2Var = new js2(th, false);
            }
            Object obj = m03.a;
            if (js2Var != obj && (C = v2cVar.C(js2Var)) != eqd.b) {
                if (C instanceof js2) {
                    Throwable th2 = ((js2) C).a;
                    if ((th2 instanceof u2c) && ((u2c) th2).a == v2cVar) {
                        if (js2Var instanceof js2) {
                            throw ((js2) js2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    js2Var = eqd.a(C);
                }
                return js2Var;
            }
            return obj;
        }
        throw new u2c("Timed out immediately", null);
    }
}
