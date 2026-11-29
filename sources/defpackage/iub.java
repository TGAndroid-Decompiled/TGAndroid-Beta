package defpackage;

import sun.misc.Unsafe;
public final class iub extends ex5 {
    public static final long h = fy.a.objectFieldOffset(iub.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public lq3 f;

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
            Unsafe unsafe = fy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            iub iubVar = this;
            if (unsafe.compareAndSwapInt(iubVar, h, intVolatile, 2)) {
                iubVar.e.interrupt();
                unsafe.putIntVolatile(iubVar, j, 3);
                return;
            }
            this = iubVar;
        }
    }

    public final void m() {
        iub iubVar;
        while (true) {
            Unsafe unsafe = fy.a;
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
                iubVar = this;
            } else {
                iubVar = this;
                if (unsafe.compareAndSwapInt(iubVar, j, intVolatile, 1)) {
                    lq3 lq3Var = iubVar.f;
                    if (lq3Var != null) {
                        lq3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = iubVar;
        }
    }
}
