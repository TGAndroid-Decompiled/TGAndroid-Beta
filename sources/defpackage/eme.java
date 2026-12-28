package defpackage;
public abstract class eme {
    public static final ThreadLocal a = new ThreadLocal();

    public static f84 a() {
        ThreadLocal threadLocal = a;
        f84 f84Var = (f84) threadLocal.get();
        if (f84Var == null) {
            rm0 rm0Var = new rm0(Thread.currentThread());
            threadLocal.set(rm0Var);
            return rm0Var;
        }
        return f84Var;
    }
}
