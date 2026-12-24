package defpackage;
public abstract class vbc {
    public static final ThreadLocal a = new ThreadLocal();

    public static bc4 a() {
        ThreadLocal threadLocal = a;
        bc4 bc4Var = (bc4) threadLocal.get();
        if (bc4Var == null) {
            rn0 rn0Var = new rn0(Thread.currentThread());
            threadLocal.set(rn0Var);
            return rn0Var;
        }
        return bc4Var;
    }
}
