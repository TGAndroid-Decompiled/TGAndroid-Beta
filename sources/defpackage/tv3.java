package defpackage;

import sun.misc.Unsafe;
public final class tv3 extends nba {
    public static final long f = ez.a.objectFieldOffset(tv3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    nrc.c(fdf.a(this.e), s0f.a(obj));
                    return;
                } else {
                    qac.g("Already resumed");
                    return;
                }
            }
            tv3 tv3Var = this;
            if (unsafe.compareAndSwapInt(tv3Var, j, 0, 2)) {
                return;
            }
            this = tv3Var;
        }
    }
}
