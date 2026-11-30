package defpackage;
public abstract class avb {
    public static final ThreadLocal a = new ThreadLocal();

    public static k54 a() {
        ThreadLocal threadLocal = a;
        k54 k54Var = (k54) threadLocal.get();
        if (k54Var == null) {
            qk0 qk0Var = new qk0(Thread.currentThread());
            threadLocal.set(qk0Var);
            return qk0Var;
        }
        return k54Var;
    }
}
