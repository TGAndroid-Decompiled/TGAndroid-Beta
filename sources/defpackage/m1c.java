package defpackage;
public abstract class m1c {
    public static final ThreadLocal a = new ThreadLocal();

    public static y74 a() {
        ThreadLocal threadLocal = a;
        y74 y74Var = (y74) threadLocal.get();
        if (y74Var == null) {
            am0 am0Var = new am0(Thread.currentThread());
            threadLocal.set(am0Var);
            return am0Var;
        }
        return y74Var;
    }
}
