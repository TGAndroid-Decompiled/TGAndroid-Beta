package defpackage;
public abstract class stb {
    public static final ThreadLocal a = new ThreadLocal();

    public static i54 a() {
        ThreadLocal threadLocal = a;
        i54 i54Var = (i54) threadLocal.get();
        if (i54Var == null) {
            qk0 qk0Var = new qk0(Thread.currentThread());
            threadLocal.set(qk0Var);
            return qk0Var;
        }
        return i54Var;
    }
}
