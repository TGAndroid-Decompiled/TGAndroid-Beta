package defpackage;
public abstract class l1e {
    public static final Object a(qy2 qy2Var, Object obj, Object obj2, hu4 hu4Var, dy2 dy2Var) {
        Object c = wnd.c(qy2Var, obj2);
        try {
            fva fvaVar = new fva(dy2Var, qy2Var);
            ucc.a(2, hu4Var);
            Object invoke = hu4Var.invoke(obj, fvaVar);
            wnd.a(qy2Var, c);
            if (invoke == zy2.a) {
                dy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            wnd.a(qy2Var, c);
            throw th;
        }
    }
}
