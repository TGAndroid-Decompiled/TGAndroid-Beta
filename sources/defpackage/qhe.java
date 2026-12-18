package defpackage;
public abstract class qhe {
    public static final Object a(i13 i13Var, Object obj, Object obj2, l05 l05Var, v03 v03Var) {
        Object c = r3e.c(i13Var, obj2);
        try {
            v7b v7bVar = new v7b(v03Var, i13Var);
            oqc.a(2, l05Var);
            Object invoke = l05Var.invoke(obj, v7bVar);
            r3e.a(i13Var, c);
            if (invoke == r13.a) {
                v03Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            r3e.a(i13Var, c);
            throw th;
        }
    }
}
