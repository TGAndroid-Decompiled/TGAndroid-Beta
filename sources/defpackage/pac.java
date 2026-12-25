package defpackage;

import sun.misc.Unsafe;
public final class pac extends i86 {
    public static final long h = ez.a.objectFieldOffset(pac.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public yv3 f;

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
            Unsafe unsafe = ez.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            pac pacVar = this;
            if (unsafe.compareAndSwapInt(pacVar, h, intVolatile, 2)) {
                pacVar.e.interrupt();
                unsafe.putIntVolatile(pacVar, j, 3);
                return;
            }
            this = pacVar;
        }
    }

    public final void m() {
        pac pacVar;
        while (true) {
            Unsafe unsafe = ez.a;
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
                pacVar = this;
            } else {
                pacVar = this;
                if (unsafe.compareAndSwapInt(pacVar, j, intVolatile, 1)) {
                    yv3 yv3Var = pacVar.f;
                    if (yv3Var != null) {
                        yv3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = pacVar;
        }
    }
}
