package defpackage;

import sun.misc.Unsafe;
public final class jr3 extends g2a {
    public static final long f = cy.a.objectFieldOffset(jr3.class.getDeclaredField("_decision$volatile"));
    private volatile int _decision$volatile;

    @Override
    public final void f(Object obj) {
        g(obj);
    }

    @Override
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    hgc.c(ize.a(this.e), z7e.a(obj));
                    return;
                } else {
                    bqb.d("Already resumed");
                    return;
                }
            }
            jr3 jr3Var = this;
            if (unsafe.compareAndSwapInt(jr3Var, j, 0, 2)) {
                return;
            }
            this = jr3Var;
        }
    }
}
