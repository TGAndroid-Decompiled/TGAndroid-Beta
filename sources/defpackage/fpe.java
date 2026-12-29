package defpackage;

import sun.misc.Unsafe;
public final class fpe extends m26 {
    public static final long h = ny.a.objectFieldOffset(fpe.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public us3 f;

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
            fpe fpeVar = this;
            if (unsafe.compareAndSwapInt(fpeVar, h, intVolatile, 2)) {
                fpeVar.e.interrupt();
                unsafe.putIntVolatile(fpeVar, j, 3);
                return;
            }
            this = fpeVar;
        }
    }

    public final void m() {
        fpe fpeVar;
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
                fpeVar = this;
            } else {
                fpeVar = this;
                if (unsafe.compareAndSwapInt(fpeVar, j, intVolatile, 1)) {
                    us3 us3Var = fpeVar.f;
                    if (us3Var != null) {
                        us3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = fpeVar;
        }
    }
}
