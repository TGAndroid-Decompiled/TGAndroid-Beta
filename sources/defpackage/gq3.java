package defpackage;

import sun.misc.Unsafe;
public final class gq3 extends cz9 {
    public static final long f = dx.a.objectFieldOffset(gq3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    ucc.c(sve.a(this.e), m4e.a(obj));
                    return;
                } else {
                    qmb.g("Already resumed");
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
