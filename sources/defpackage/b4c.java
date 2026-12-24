package defpackage;

import sun.misc.Unsafe;
public final class b4c extends j26 {
    public static final long h = cy.a.objectFieldOffset(b4c.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public hs3 f;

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
            b4c b4cVar = this;
            if (unsafe.compareAndSwapInt(b4cVar, h, intVolatile, 2)) {
                b4cVar.e.interrupt();
                unsafe.putIntVolatile(b4cVar, j, 3);
                return;
            }
            this = b4cVar;
        }
    }

    public final void m() {
        b4c b4cVar;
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
                b4cVar = this;
            } else {
                b4cVar = this;
                if (unsafe.compareAndSwapInt(b4cVar, j, intVolatile, 1)) {
                    hs3 hs3Var = b4cVar.f;
                    if (hs3Var != null) {
                        hs3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = b4cVar;
        }
    }
}
