package defpackage;

import sun.misc.Unsafe;
public final class g1c extends t16 {
    public static final long h = cy.a.objectFieldOffset(g1c.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public bs3 f;

    public static void n(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            g1c g1cVar = this;
            if (unsafe.compareAndSwapInt(g1cVar, h, intVolatile, 2)) {
                g1cVar.e.interrupt();
                unsafe.putIntVolatile(g1cVar, j, 3);
                return;
            }
            this = g1cVar;
        }
    }

    public final void m() {
        g1c g1cVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        n(intVolatile);
                        throw null;
                    }
                }
                g1cVar = this;
            } else {
                g1cVar = this;
                if (unsafe.compareAndSwapInt(g1cVar, j, intVolatile, 1)) {
                    bs3 bs3Var = g1cVar.f;
                    if (bs3Var != null) {
                        bs3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = g1cVar;
        }
    }
}
