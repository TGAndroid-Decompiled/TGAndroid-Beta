package defpackage;
public abstract class fub {
    public static final ThreadLocal a = new ThreadLocal();

    public static d64 a() {
        ThreadLocal threadLocal = a;
        d64 d64Var = (d64) threadLocal.get();
        if (d64Var == null) {
            ql0 ql0Var = new ql0(Thread.currentThread());
            threadLocal.set(ql0Var);
            return ql0Var;
        }
        return d64Var;
    }
}
