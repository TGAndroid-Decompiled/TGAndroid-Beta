package defpackage;
public abstract class ibf {
    public static final Object a(x1a x1aVar, x1a x1aVar2, rv4 rv4Var) {
        Object xr2Var;
        Object C;
        try {
            vfc.a(2, rv4Var);
            xr2Var = rv4Var.invoke(x1aVar2, x1aVar);
        } catch (Throwable th) {
            xr2Var = new xr2(th, false);
        }
        zz2 zz2Var = zz2.a;
        if (xr2Var != zz2Var && (C = x1aVar.C(xr2Var)) != cod.b) {
            if (!(C instanceof xr2)) {
                return cod.a(C);
            }
            throw ((xr2) C).a;
        }
        return zz2Var;
    }
}
