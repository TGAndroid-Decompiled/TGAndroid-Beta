package defpackage;
public abstract class k9h {
    public static final Object a(long j, k15 k15Var, p13 p13Var) {
        Object ju2Var;
        Object C;
        if (j > 0) {
            rwd rwdVar = new rwd(j, p13Var);
            xyg.c(rwdVar, true, new vv3(eqg.b(rwdVar.e.getContext()).a(rwdVar.f, rwdVar, rwdVar.d)));
            try {
                ace.a(2, k15Var);
                ju2Var = k15Var.invoke(rwdVar, rwdVar);
            } catch (Throwable th) {
                ju2Var = new ju2(th, false);
            }
            Object obj = l23.a;
            if (ju2Var != obj && (C = rwdVar.C(ju2Var)) != mmf.b) {
                if (C instanceof ju2) {
                    Throwable th2 = ((ju2) C).a;
                    if ((th2 instanceof qwd) && ((qwd) th2).a == rwdVar) {
                        if (ju2Var instanceof ju2) {
                            throw ((ju2) ju2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    ju2Var = mmf.a(C);
                }
                return ju2Var;
            }
            return obj;
        }
        throw new qwd("Timed out immediately", null);
    }
}
