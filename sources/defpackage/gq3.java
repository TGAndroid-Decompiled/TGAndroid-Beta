package defpackage;

import sun.misc.Unsafe;
public final class gq3 extends cx9 {
    public static final long f = fy.a.objectFieldOffset(gq3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = fy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    tac.c(hte.a(this.e), r1e.a(obj));
                    return;
                } else {
                    okb.g("Already resumed");
                    return;
                }
            }
            gq3 gq3Var = this;
            if (unsafe.compareAndSwapInt(gq3Var, j, 0, 2)) {
                return;
            }
            this = gq3Var;
        }
    }
}
