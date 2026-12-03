package defpackage;
public abstract class b7f {
    public static final Object a(long j, bv4 bv4Var, xy2 xy2Var) {
        Object pr2Var;
        Object C;
        if (j > 0) {
            kyb kybVar = new kyb(j, xy2Var);
            cxe.c(kybVar, true, new hr3(yoe.b(kybVar.e.getContext()).a(kybVar.f, kybVar, kybVar.d)));
            try {
                rdc.a(2, bv4Var);
                pr2Var = bv4Var.invoke(kybVar, kybVar);
            } catch (Throwable th) {
                pr2Var = new pr2(th, false);
            }
            Object obj = tz2.a;
            if (pr2Var != obj && (C = kybVar.C(pr2Var)) != vld.b) {
                if (C instanceof pr2) {
                    Throwable th2 = ((pr2) C).a;
                    if ((th2 instanceof jyb) && ((jyb) th2).a == kybVar) {
                        if (pr2Var instanceof pr2) {
                            throw ((pr2) pr2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    pr2Var = vld.a(C);
                }
                return pr2Var;
            }
            return obj;
        }
        throw new jyb("Timed out immediately", null);
    }
}
