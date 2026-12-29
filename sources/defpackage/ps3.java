package defpackage;

import sun.misc.Unsafe;
public final class ps3 extends i4a {
    public static final long f = ny.a.objectFieldOffset(ps3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    k6f.c(ish.a(this.e), ggh.a(obj));
                    return;
                } else {
                    rfe.b("Already resumed");
                    return;
                }
            }
            ps3 ps3Var = this;
            if (unsafe.compareAndSwapInt(ps3Var, j, 0, 2)) {
                return;
            }
            this = ps3Var;
        }
    }
}
