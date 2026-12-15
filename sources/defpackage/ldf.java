package defpackage;
public abstract class ldf {
    public static final Object a(g3a g3aVar, g3a g3aVar2, gw4 gw4Var) {
        Object js2Var;
        Object C;
        try {
            vhc.a(2, gw4Var);
            js2Var = gw4Var.invoke(g3aVar2, g3aVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        m03 m03Var = m03.a;
        if (js2Var != m03Var && (C = g3aVar.C(js2Var)) != eqd.b) {
            if (!(C instanceof js2)) {
                return eqd.a(C);
            }
            throw ((js2) C).a;
        }
        return m03Var;
    }
}
