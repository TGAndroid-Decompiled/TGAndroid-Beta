package defpackage;
public abstract class sbf {
    public static final Object a(long j, hw4 hw4Var, qz2 qz2Var) {
        Object js2Var;
        Object C;
        if (j > 0) {
            x2c x2cVar = new x2c(j, qz2Var);
            u1f.c(x2cVar, true, new fs3(kte.b(x2cVar.e.getContext()).a(x2cVar.f, x2cVar, x2cVar.d)));
            try {
                xhc.a(2, hw4Var);
                js2Var = hw4Var.invoke(x2cVar, x2cVar);
            } catch (Throwable th) {
                js2Var = new js2(th, false);
            }
            Object obj = m03.a;
            if (js2Var != obj && (C = x2cVar.C(js2Var)) != gqd.b) {
                if (C instanceof js2) {
                    Throwable th2 = ((js2) C).a;
                    if ((th2 instanceof w2c) && ((w2c) th2).a == x2cVar) {
                        if (js2Var instanceof js2) {
                            throw ((js2) js2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    js2Var = gqd.a(C);
                }
                return js2Var;
            }
            return obj;
        }
        throw new w2c("Timed out immediately", null);
    }
}
