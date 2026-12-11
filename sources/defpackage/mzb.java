package defpackage;
public abstract class mzb {
    public static final ThreadLocal a = new ThreadLocal();

    public static h74 a() {
        ThreadLocal threadLocal = a;
        h74 h74Var = (h74) threadLocal.get();
        if (h74Var == null) {
            am0 am0Var = new am0(Thread.currentThread());
            threadLocal.set(am0Var);
            return am0Var;
        }
        return h74Var;
    }
}
