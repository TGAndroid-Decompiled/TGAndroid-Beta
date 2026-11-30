package defpackage;

import sun.misc.Unsafe;
public final class jp3 extends sw9 {
    public static final long f = ex.a.objectFieldOffset(jp3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    iac.c(use.a(this.e), m0e.a(obj));
                    return;
                } else {
                    wtb.i("Already resumed");
                    return;
                }
            }
            jp3 jp3Var = this;
            if (unsafe.compareAndSwapInt(jp3Var, j, 0, 2)) {
                return;
            }
            this = jp3Var;
        }
    }
}
