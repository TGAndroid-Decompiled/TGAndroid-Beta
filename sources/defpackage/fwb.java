package defpackage;
public abstract class fwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static g64 a() {
        ThreadLocal threadLocal = a;
        g64 g64Var = (g64) threadLocal.get();
        if (g64Var == null) {
            bl0 bl0Var = new bl0(Thread.currentThread());
            threadLocal.set(bl0Var);
            return bl0Var;
        }
        return g64Var;
    }
}
