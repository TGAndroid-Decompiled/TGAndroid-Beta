package defpackage;
public abstract class jnf {
    public static final Object a(long j, l05 l05Var, v03 v03Var) {
        Object ot2Var;
        Object C;
        if (j > 0) {
            ibc ibcVar = new ibc(j, v03Var);
            ddf.c(ibcVar, true, new uu3(g4f.b(ibcVar.e.getContext()).a(ibcVar.f, ibcVar, ibcVar.d)));
            try {
                oqc.a(2, l05Var);
                ot2Var = l05Var.invoke(ibcVar, ibcVar);
            } catch (Throwable th) {
                ot2Var = new ot2(th, false);
            }
            Object obj = r13.a;
            if (ot2Var != obj && (C = ibcVar.C(ot2Var)) != q0e.b) {
                if (C instanceof ot2) {
                    Throwable th2 = ((ot2) C).a;
                    if ((th2 instanceof hbc) && ((hbc) th2).a == ibcVar) {
                        if (ot2Var instanceof ot2) {
                            throw ((ot2) ot2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    ot2Var = q0e.a(C);
                }
                return ot2Var;
            }
            return obj;
        }
        throw new hbc("Timed out immediately", null);
    }
}
