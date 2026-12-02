package defpackage;

import sun.misc.Unsafe;
public final class ar3 extends tz9 {
    public static final long f = qx.a.objectFieldOffset(ar3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    rdc.c(rwe.a(this.e), m5e.a(obj));
                    return;
                } else {
                    knb.g("Already resumed");
                    return;
                }
            }
            ar3 ar3Var = this;
            if (unsafe.compareAndSwapInt(ar3Var, j, 0, 2)) {
                return;
            }
            this = ar3Var;
        }
    }
}
