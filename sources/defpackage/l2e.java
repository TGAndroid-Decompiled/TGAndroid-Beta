package defpackage;
public abstract class l2e {
    public static final Object a(jz2 jz2Var, Object obj, Object obj2, zu4 zu4Var, wy2 wy2Var) {
        Object c = wod.c(jz2Var, obj2);
        try {
            yva yvaVar = new yva(wy2Var, jz2Var);
            qdc.a(2, zu4Var);
            Object invoke = zu4Var.invoke(obj, yvaVar);
            wod.a(jz2Var, c);
            if (invoke == sz2.a) {
                wy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            wod.a(jz2Var, c);
            throw th;
        }
    }
}
