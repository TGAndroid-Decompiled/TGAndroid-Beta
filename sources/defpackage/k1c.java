package defpackage;
public abstract class k1c {
    public static final ThreadLocal a = new ThreadLocal();

    public static x74 a() {
        ThreadLocal threadLocal = a;
        x74 x74Var = (x74) threadLocal.get();
        if (x74Var == null) {
            am0 am0Var = new am0(Thread.currentThread());
            threadLocal.set(am0Var);
            return am0Var;
        }
        return x74Var;
    }
}
