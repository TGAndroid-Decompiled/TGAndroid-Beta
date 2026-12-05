package defpackage;
public abstract class qyb {
    public static final ThreadLocal a = new ThreadLocal();

    public static a74 a() {
        ThreadLocal threadLocal = a;
        a74 a74Var = (a74) threadLocal.get();
        if (a74Var == null) {
            ol0 ol0Var = new ol0(Thread.currentThread());
            threadLocal.set(ol0Var);
            return ol0Var;
        }
        return a74Var;
    }
}
