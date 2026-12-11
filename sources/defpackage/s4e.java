package defpackage;
public abstract class s4e {
    public static final Object a(qz2 qz2Var, Object obj, Object obj2, rv4 rv4Var, dz2 dz2Var) {
        Object c = crd.c(qz2Var, obj2);
        try {
            lya lyaVar = new lya(dz2Var, qz2Var);
            vfc.a(2, rv4Var);
            Object invoke = rv4Var.invoke(obj, lyaVar);
            crd.a(qz2Var, c);
            if (invoke == zz2.a) {
                dz2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            crd.a(qz2Var, c);
            throw th;
        }
    }
}
