package defpackage;

import sun.misc.Unsafe;
public final class hme extends l26 {
    public static final long h = ny.a.objectFieldOffset(hme.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public ts3 f;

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
            Unsafe unsafe = ny.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            hme hmeVar = this;
            if (unsafe.compareAndSwapInt(hmeVar, h, intVolatile, 2)) {
                hmeVar.e.interrupt();
                unsafe.putIntVolatile(hmeVar, j, 3);
                return;
            }
            this = hmeVar;
        }
    }

    public final void m() {
        hme hmeVar;
        while (true) {
            Unsafe unsafe = ny.a;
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
                hmeVar = this;
            } else {
                hmeVar = this;
                if (unsafe.compareAndSwapInt(hmeVar, j, intVolatile, 1)) {
                    ts3 ts3Var = hmeVar.f;
                    if (ts3Var != null) {
                        ts3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = hmeVar;
        }
    }
}
