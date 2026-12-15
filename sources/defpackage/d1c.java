package defpackage;
public abstract class d1c {
    public static final ThreadLocal a = new ThreadLocal();

    public static v74 a() {
        ThreadLocal threadLocal = a;
        v74 v74Var = (v74) threadLocal.get();
        if (v74Var == null) {
            am0 am0Var = new am0(Thread.currentThread());
            threadLocal.set(am0Var);
            return am0Var;
        }
        return v74Var;
    }
}
