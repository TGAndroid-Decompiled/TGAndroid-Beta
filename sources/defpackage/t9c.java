package defpackage;
public abstract class t9c {
    public static final ThreadLocal a = new ThreadLocal();

    public static ua4 a() {
        ThreadLocal threadLocal = a;
        ua4 ua4Var = (ua4) threadLocal.get();
        if (ua4Var == null) {
            qm0 qm0Var = new qm0(Thread.currentThread());
            threadLocal.set(qm0Var);
            return qm0Var;
        }
        return ua4Var;
    }
}
