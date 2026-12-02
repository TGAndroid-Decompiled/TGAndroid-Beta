package defpackage;
public abstract class axb {
    public static final ThreadLocal a = new ThreadLocal();

    public static a74 a() {
        ThreadLocal threadLocal = a;
        a74 a74Var = (a74) threadLocal.get();
        if (a74Var == null) {
            nl0 nl0Var = new nl0(Thread.currentThread());
            threadLocal.set(nl0Var);
            return nl0Var;
        }
        return a74Var;
    }
}
