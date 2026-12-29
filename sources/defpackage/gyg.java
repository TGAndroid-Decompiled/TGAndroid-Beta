package defpackage;
public abstract class gyg {
    public static final Object a(jz2 jz2Var, Object obj, Object obj2, lx4 lx4Var, wy2 wy2Var) {
        Object c = ojg.c(jz2Var, obj2);
        try {
            e0b e0bVar = new e0b(wy2Var, jz2Var);
            k6f.a(2, lx4Var);
            Object invoke = lx4Var.invoke(obj, e0bVar);
            ojg.a(jz2Var, c);
            if (invoke == sz2.a) {
                wy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            ojg.a(jz2Var, c);
            throw th;
        }
    }
}
