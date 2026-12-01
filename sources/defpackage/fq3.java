package defpackage;

import sun.misc.Unsafe;
public final class fq3 extends zy9 {
    public static final long f = dx.a.objectFieldOffset(fq3.class.getDeclaredField("_decision$volatile"));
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
                    rcc.c(pve.a(this.e), j4e.a(obj));
                    return;
                } else {
                    nmb.g("Already resumed");
                    return;
                }
            }
            fq3 fq3Var = this;
            if (unsafe.compareAndSwapInt(fq3Var, j, 0, 2)) {
                return;
            }
            this = fq3Var;
        }
    }
}
