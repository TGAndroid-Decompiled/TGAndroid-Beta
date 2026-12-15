package defpackage;

import sun.misc.Unsafe;
public final class p1c extends w16 {
    public static final long h = cy.a.objectFieldOffset(p1c.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public es3 f;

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
            p1c p1cVar = this;
            if (unsafe.compareAndSwapInt(p1cVar, h, intVolatile, 2)) {
                p1cVar.e.interrupt();
                unsafe.putIntVolatile(p1cVar, j, 3);
                return;
            }
            this = p1cVar;
        }
    }

    public final void m() {
        p1c p1cVar;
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
                p1cVar = this;
            } else {
                p1cVar = this;
                if (unsafe.compareAndSwapInt(p1cVar, j, intVolatile, 1)) {
                    es3 es3Var = p1cVar.f;
                    if (es3Var != null) {
                        es3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = p1cVar;
        }
    }
}
