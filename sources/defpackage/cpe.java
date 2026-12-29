package defpackage;
public abstract class cpe {
    public static final ThreadLocal a = new ThreadLocal();

    public static g84 a() {
        ThreadLocal threadLocal = a;
        g84 g84Var = (g84) threadLocal.get();
        if (g84Var == null) {
            rm0 rm0Var = new rm0(Thread.currentThread());
            threadLocal.set(rm0Var);
            return rm0Var;
        }
        return g84Var;
    }
}
