package defpackage;

import sun.misc.Unsafe;
public final class pv3 extends fca {
    public static final long f = cz.a.objectFieldOffset(pv3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    ace.c(uxg.a(this.e), hlg.a(obj));
                    return;
                } else {
                    dld.b("Already resumed");
                    return;
                }
            }
            pv3 pv3Var = this;
            if (unsafe.compareAndSwapInt(pv3Var, j, 0, 2)) {
                return;
            }
            this = pv3Var;
        }
    }
}
