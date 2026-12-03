package defpackage;
public abstract class b7f {
    public static final Object a(long j, zu4 zu4Var, wy2 wy2Var) {
        Object or2Var;
        Object C;
        if (j > 0) {
            kyb kybVar = new kyb(j, wy2Var);
            cxe.c(kybVar, true, new gr3(yoe.b(kybVar.e.getContext()).a(kybVar.f, kybVar, kybVar.d)));
            try {
                qdc.a(2, zu4Var);
                or2Var = zu4Var.invoke(kybVar, kybVar);
            } catch (Throwable th) {
                or2Var = new or2(th, false);
            }
            Object obj = sz2.a;
            if (or2Var != obj && (C = kybVar.C(or2Var)) != vld.b) {
                if (C instanceof or2) {
                    Throwable th2 = ((or2) C).a;
                    if ((th2 instanceof jyb) && ((jyb) th2).a == kybVar) {
                        if (or2Var instanceof or2) {
                            throw ((or2) or2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    or2Var = vld.a(C);
                }
                return or2Var;
            }
            return obj;
        }
        throw new jyb("Timed out immediately", null);
    }
}
