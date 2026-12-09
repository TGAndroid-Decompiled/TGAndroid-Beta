package defpackage;

import sun.misc.Unsafe;
public final class uzb extends z06 {
    public static final long h = cy.a.objectFieldOffset(uzb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public or3 f;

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
            uzb uzbVar = this;
            if (unsafe.compareAndSwapInt(uzbVar, h, intVolatile, 2)) {
                uzbVar.e.interrupt();
                unsafe.putIntVolatile(uzbVar, j, 3);
                return;
            }
            this = uzbVar;
        }
    }

    public final void m() {
        uzb uzbVar;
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
                uzbVar = this;
            } else {
                uzbVar = this;
                if (unsafe.compareAndSwapInt(uzbVar, j, intVolatile, 1)) {
                    or3 or3Var = uzbVar.f;
                    if (or3Var != null) {
                        or3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = uzbVar;
        }
    }
}
