package defpackage;

import sun.misc.Unsafe;
public final class cvd extends d86 {
    public static final long h = cz.a.objectFieldOffset(cvd.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public uv3 f;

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
            Unsafe unsafe = cz.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            cvd cvdVar = this;
            if (unsafe.compareAndSwapInt(cvdVar, h, intVolatile, 2)) {
                cvdVar.e.interrupt();
                unsafe.putIntVolatile(cvdVar, j, 3);
                return;
            }
            this = cvdVar;
        }
    }

    public final void m() {
        cvd cvdVar;
        while (true) {
            Unsafe unsafe = cz.a;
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
                cvdVar = this;
            } else {
                cvdVar = this;
                if (unsafe.compareAndSwapInt(cvdVar, j, intVolatile, 1)) {
                    uv3 uv3Var = cvdVar.f;
                    if (uv3Var != null) {
                        uv3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = cvdVar;
        }
    }
}
