package defpackage;
public abstract class rzb {
    public static final ThreadLocal a = new ThreadLocal();

    public static i74 a() {
        ThreadLocal threadLocal = a;
        i74 i74Var = (i74) threadLocal.get();
        if (i74Var == null) {
            zl0 zl0Var = new zl0(Thread.currentThread());
            threadLocal.set(zl0Var);
            return zl0Var;
        }
        return i74Var;
    }
}
