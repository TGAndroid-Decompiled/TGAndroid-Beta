package defpackage;
public abstract class l2e {
    public static final Object a(kz2 kz2Var, Object obj, Object obj2, bv4 bv4Var, xy2 xy2Var) {
        Object c = wod.c(kz2Var, obj2);
        try {
            zva zvaVar = new zva(xy2Var, kz2Var);
            rdc.a(2, bv4Var);
            Object invoke = bv4Var.invoke(obj, zvaVar);
            wod.a(kz2Var, c);
            if (invoke == tz2.a) {
                xy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            wod.a(kz2Var, c);
            throw th;
        }
    }
}
