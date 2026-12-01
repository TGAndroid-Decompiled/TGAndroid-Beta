package defpackage;
public abstract class i1e {
    public static final Object a(qy2 qy2Var, Object obj, Object obj2, gu4 gu4Var, dy2 dy2Var) {
        Object c = tnd.c(qy2Var, obj2);
        try {
            cva cvaVar = new cva(dy2Var, qy2Var);
            rcc.a(2, gu4Var);
            Object invoke = gu4Var.invoke(obj, cvaVar);
            tnd.a(qy2Var, c);
            if (invoke == zy2.a) {
                dy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            tnd.a(qy2Var, c);
            throw th;
        }
    }
}
