package defpackage;
public abstract class qbf {
    public static final Object a(g2a g2aVar, g2a g2aVar2, tv4 tv4Var) {
        Object yr2Var;
        Object C;
        try {
            hgc.a(2, tv4Var);
            yr2Var = tv4Var.invoke(g2aVar2, g2aVar);
        } catch (Throwable th) {
            yr2Var = new yr2(th, false);
        }
        c03 c03Var = c03.a;
        if (yr2Var != c03Var && (C = g2aVar.C(yr2Var)) != jod.b) {
            if (!(C instanceof yr2)) {
                return jod.a(C);
            }
            throw ((yr2) C).a;
        }
        return c03Var;
    }
}
