package defpackage;

import sun.misc.Unsafe;
public final class r1c extends y16 {
    public static final long h = cy.a.objectFieldOffset(r1c.class.getDeclaredField("_state$volatile"));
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
            r1c r1cVar = this;
            if (unsafe.compareAndSwapInt(r1cVar, h, intVolatile, 2)) {
                r1cVar.e.interrupt();
                unsafe.putIntVolatile(r1cVar, j, 3);
                return;
            }
            this = r1cVar;
        }
    }

    public final void m() {
        r1c r1cVar;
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
                r1cVar = this;
            } else {
                r1cVar = this;
                if (unsafe.compareAndSwapInt(r1cVar, j, intVolatile, 1)) {
                    es3 es3Var = r1cVar.f;
                    if (es3Var != null) {
                        es3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = r1cVar;
        }
    }
}
