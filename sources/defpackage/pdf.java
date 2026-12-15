package defpackage;
public abstract class pdf {
    public static final Object a(j3a j3aVar, j3a j3aVar2, jw4 jw4Var) {
        Object js2Var;
        Object C;
        try {
            zhc.a(2, jw4Var);
            js2Var = jw4Var.invoke(j3aVar2, j3aVar);
        } catch (Throwable th) {
            js2Var = new js2(th, false);
        }
        m03 m03Var = m03.a;
        if (js2Var != m03Var && (C = j3aVar.C(js2Var)) != iqd.b) {
            if (!(C instanceof js2)) {
                return iqd.a(C);
            }
            throw ((js2) C).a;
        }
        return m03Var;
    }
}
