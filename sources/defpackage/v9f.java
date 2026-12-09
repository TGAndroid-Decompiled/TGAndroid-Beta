package defpackage;
public abstract class v9f {
    public static final Object a(long j, tv4 tv4Var, gz2 gz2Var) {
        Object yr2Var;
        Object C;
        if (j > 0) {
            b1c b1cVar = new b1c(j, gz2Var);
            wze.c(b1cVar, true, new pr3(mre.b(b1cVar.e.getContext()).a(b1cVar.f, b1cVar, b1cVar.d)));
            try {
                hgc.a(2, tv4Var);
                yr2Var = tv4Var.invoke(b1cVar, b1cVar);
            } catch (Throwable th) {
                yr2Var = new yr2(th, false);
            }
            Object obj = c03.a;
            if (yr2Var != obj && (C = b1cVar.C(yr2Var)) != jod.b) {
                if (C instanceof yr2) {
                    Throwable th2 = ((yr2) C).a;
                    if ((th2 instanceof a1c) && ((a1c) th2).a == b1cVar) {
                        if (yr2Var instanceof yr2) {
                            throw ((yr2) yr2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    yr2Var = jod.a(C);
                }
                return yr2Var;
            }
            return obj;
        }
        throw new a1c("Timed out immediately", null);
    }
}
