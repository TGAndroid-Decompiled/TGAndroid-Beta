package defpackage;
public abstract class iof {
    public static final Object a(zaa zaaVar, zaa zaaVar2, l05 l05Var) {
        Object ot2Var;
        Object C;
        try {
            oqc.a(2, l05Var);
            ot2Var = l05Var.invoke(zaaVar2, zaaVar);
        } catch (Throwable th) {
            ot2Var = new ot2(th, false);
        }
        r13 r13Var = r13.a;
        if (ot2Var != r13Var && (C = zaaVar.C(ot2Var)) != q0e.b) {
            if (!(C instanceof ot2)) {
                return q0e.a(C);
            }
            throw ((ot2) C).a;
        }
        return r13Var;
    }
}
