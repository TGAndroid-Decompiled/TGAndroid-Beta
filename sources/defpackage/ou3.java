package defpackage;

import sun.misc.Unsafe;
public final class ou3 extends zaa {
    public static final long f = ey.a.objectFieldOffset(ou3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    hd8.b(wbf.a(this.e), hze.a(obj));
                    return;
                } else {
                    wzb.b("Already resumed");
                    return;
                }
            }
            ou3 ou3Var = this;
            if (unsafe.compareAndSwapInt(ou3Var, j, 0, 2)) {
                return;
            }
            this = ou3Var;
        }
    }
}
