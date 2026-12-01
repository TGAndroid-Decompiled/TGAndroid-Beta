package defpackage;
public abstract class cwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static f64 a() {
        ThreadLocal threadLocal = a;
        f64 f64Var = (f64) threadLocal.get();
        if (f64Var == null) {
            bl0 bl0Var = new bl0(Thread.currentThread());
            threadLocal.set(bl0Var);
            return bl0Var;
        }
        return f64Var;
    }
}
