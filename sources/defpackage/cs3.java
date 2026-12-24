package defpackage;

import sun.misc.Unsafe;
public final class cs3 extends d5a {
    public static final long f = cy.a.objectFieldOffset(cs3.class.getDeclaredField("_decision$volatile"));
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
                    k88.b(l4f.a(this.e), ade.a(obj));
                    return;
                } else {
                    cub.b("Already resumed");
                    return;
                }
            }
            cs3 cs3Var = this;
            if (unsafe.compareAndSwapInt(cs3Var, j, 0, 2)) {
                return;
            }
            this = cs3Var;
        }
    }
}
