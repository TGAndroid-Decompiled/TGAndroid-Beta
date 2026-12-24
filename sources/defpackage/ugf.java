package defpackage;
public abstract class ugf {
    public static final Object a(d5a d5aVar, d5a d5aVar2, ow4 ow4Var) {
        Object hs2Var;
        Object C;
        try {
            nkc.a(2, ow4Var);
            hs2Var = ow4Var.invoke(d5aVar2, d5aVar);
        } catch (Throwable th) {
            hs2Var = new hs2(th, false);
        }
        j03 j03Var = j03.a;
        if (hs2Var != j03Var && (C = d5aVar.C(hs2Var)) != ltd.b) {
            if (!(C instanceof hs2)) {
                return ltd.a(C);
            }
            throw ((hs2) C).a;
        }
        return j03Var;
    }
}
