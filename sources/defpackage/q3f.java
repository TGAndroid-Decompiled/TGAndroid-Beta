package defpackage;
public abstract class q3f {
    public static final Object a(long j, kt4 kt4Var, fy2 fy2Var) {
        Object er2Var;
        Object C;
        if (j > 0) {
            pvb pvbVar = new pvb(j, fy2Var);
            qte.c(pvbVar, true, new mq3(mle.b(pvbVar.e.getContext()).a(pvbVar.f, pvbVar, pvbVar.d)));
            try {
                tac.a(2, kt4Var);
                er2Var = kt4Var.invoke(pvbVar, pvbVar);
            } catch (Throwable th) {
                er2Var = new er2(th, false);
            }
            Object obj = bz2.a;
            if (er2Var != obj && (C = pvbVar.C(er2Var)) != mid.b) {
                if (C instanceof er2) {
                    Throwable th2 = ((er2) C).a;
                    if ((th2 instanceof ovb) && ((ovb) th2).a == pvbVar) {
                        if (er2Var instanceof er2) {
                            throw ((er2) er2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    er2Var = mid.a(C);
                }
                return er2Var;
            }
            return obj;
        }
        throw new ovb("Timed out immediately", null);
    }
}
