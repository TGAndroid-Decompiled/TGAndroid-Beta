package defpackage;

import sun.misc.Unsafe;
public final class ir3 extends x1a {
    public static final long f = ay.a.objectFieldOffset(ir3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ay.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    vfc.c(zye.a(this.e), s7e.a(obj));
                    return;
                } else {
                    xpb.d("Already resumed");
                    return;
                }
            }
            ir3 ir3Var = this;
            if (unsafe.compareAndSwapInt(ir3Var, j, 0, 2)) {
                return;
            }
            this = ir3Var;
        }
    }
}
