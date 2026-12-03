package defpackage;

import sun.misc.Unsafe;
public final class br3 extends tz9 {
    public static final long f = rx.a.objectFieldOffset(br3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = rx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    rdc.c(qwe.a(this.e), l5e.a(obj));
                    return;
                } else {
                    knb.g("Already resumed");
                    return;
                }
            }
            br3 br3Var = this;
            if (unsafe.compareAndSwapInt(br3Var, j, 0, 2)) {
                return;
            }
            this = br3Var;
        }
    }
}
