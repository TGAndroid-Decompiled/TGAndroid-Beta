package defpackage;

import sun.misc.Unsafe;
public final class kwb extends ky5 {
    public static final long h = dx.a.objectFieldOffset(kwb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public kq3 f;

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
            Unsafe unsafe = dx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            kwb kwbVar = this;
            if (unsafe.compareAndSwapInt(kwbVar, h, intVolatile, 2)) {
                kwbVar.e.interrupt();
                unsafe.putIntVolatile(kwbVar, j, 3);
                return;
            }
            this = kwbVar;
        }
    }

    public final void m() {
        kwb kwbVar;
        while (true) {
            Unsafe unsafe = dx.a;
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
                kwbVar = this;
            } else {
                kwbVar = this;
                if (unsafe.compareAndSwapInt(kwbVar, j, intVolatile, 1)) {
                    kq3 kq3Var = kwbVar.f;
                    if (kq3Var != null) {
                        kq3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = kwbVar;
        }
    }
}
