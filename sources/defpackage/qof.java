package defpackage;
public abstract class qof {
    public static final Object a(long j, o15 o15Var, v13 v13Var) {
        Object pu2Var;
        Object C;
        if (j > 0) {
            dcc dccVar = new dcc(j, v13Var);
            ief.c(dccVar, true, new zv3(p5f.b(dccVar.e.getContext()).a(dccVar.f, dccVar, dccVar.d)));
            try {
                nrc.a(2, o15Var);
                pu2Var = o15Var.invoke(dccVar, dccVar);
            } catch (Throwable th) {
                pu2Var = new pu2(th, false);
            }
            Object obj = r23.a;
            if (pu2Var != obj && (C = dccVar.C(pu2Var)) != w1e.b) {
                if (C instanceof pu2) {
                    Throwable th2 = ((pu2) C).a;
                    if ((th2 instanceof ccc) && ((ccc) th2).a == dccVar) {
                        if (pu2Var instanceof pu2) {
                            throw ((pu2) pu2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    pu2Var = w1e.a(C);
                }
                return pu2Var;
            }
            return obj;
        }
        throw new ccc("Timed out immediately", null);
    }
}
