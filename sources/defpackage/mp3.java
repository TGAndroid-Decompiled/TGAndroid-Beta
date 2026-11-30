package defpackage;

import sun.misc.Unsafe;
public final class mp3 extends ay9 {
    public static final long f = ex.a.objectFieldOffset(mp3.class.getDeclaredField("_decision$volatile"));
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
                    pbc.c(pue.a(this.e), d3e.a(obj));
                    return;
                } else {
                    llb.g("Already resumed");
                    return;
                }
            }
            mp3 mp3Var = this;
            if (unsafe.compareAndSwapInt(mp3Var, j, 0, 2)) {
                return;
            }
            this = mp3Var;
        }
    }
}
