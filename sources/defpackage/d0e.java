package defpackage;
public abstract class d0e {
    public static final Object a(xx2 xx2Var, Object obj, Object obj2, kt4 kt4Var, kx2 kx2Var) {
        Object c = smd.c(xx2Var, obj2);
        try {
            bua buaVar = new bua(kx2Var, xx2Var);
            pbc.a(2, kt4Var);
            Object invoke = kt4Var.invoke(obj, buaVar);
            smd.a(xx2Var, c);
            if (invoke == gy2.a) {
                kx2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            smd.a(xx2Var, c);
            throw th;
        }
    }
}
