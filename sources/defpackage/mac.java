package defpackage;
public abstract class mac {
    public static final ThreadLocal a = new ThreadLocal();

    public static zb4 a() {
        ThreadLocal threadLocal = a;
        zb4 zb4Var = (zb4) threadLocal.get();
        if (zb4Var == null) {
            qn0 qn0Var = new qn0(Thread.currentThread());
            threadLocal.set(qn0Var);
            return qn0Var;
        }
        return zb4Var;
    }
}
