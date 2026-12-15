package defpackage;
public abstract class ndf {
    public static final Object a(h3a h3aVar, h3a h3aVar2, hw4 hw4Var) {
        Object js2Var;
        Object C;
        try {
            xhc.a(2, hw4Var);
            js2Var = hw4Var.invoke(h3aVar2, h3aVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        m03 m03Var = m03.a;
        if (js2Var != m03Var && (C = h3aVar.C(js2Var)) != gqd.b) {
            if (!(C instanceof js2)) {
                return gqd.a(C);
            }
            throw ((js2) C).a;
        }
        return m03Var;
    }
}
