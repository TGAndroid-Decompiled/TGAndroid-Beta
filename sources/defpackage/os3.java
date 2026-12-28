package defpackage;

import sun.misc.Unsafe;
public final class os3 extends n2a {
    public static final long f = ny.a.objectFieldOffset(os3.class.getDeclaredField("_decision$volatile"));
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
                    l1g.a(dph.a(this.e), sch.a(obj));
                    return;
                } else {
                    vce.b("Already resumed");
                    return;
                }
            }
            os3 os3Var = this;
            if (unsafe.compareAndSwapInt(os3Var, j, 0, 2)) {
                return;
            }
            this = os3Var;
        }
    }
}
