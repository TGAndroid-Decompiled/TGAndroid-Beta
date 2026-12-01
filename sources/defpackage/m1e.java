package defpackage;
public abstract class m1e {
    public static final Object a(qy2 qy2Var, Object obj, Object obj2, gu4 gu4Var, dy2 dy2Var) {
        Object c = xnd.c(qy2Var, obj2);
        try {
            gva gvaVar = new gva(dy2Var, qy2Var);
            wcc.a(2, gu4Var);
            Object invoke = gu4Var.invoke(obj, gvaVar);
            xnd.a(qy2Var, c);
            if (invoke == zy2.a) {
                dy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            xnd.a(qy2Var, c);
            throw th;
        }
    }
}
