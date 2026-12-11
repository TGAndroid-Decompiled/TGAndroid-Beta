package defpackage;

import sun.misc.Unsafe;
public final class pzb extends x06 {
    public static final long h = ay.a.objectFieldOffset(pzb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public nr3 f;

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
            Unsafe unsafe = ay.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            pzb pzbVar = this;
            if (unsafe.compareAndSwapInt(pzbVar, h, intVolatile, 2)) {
                pzbVar.e.interrupt();
                unsafe.putIntVolatile(pzbVar, j, 3);
                return;
            }
            this = pzbVar;
        }
    }

    public final void m() {
        pzb pzbVar;
        while (true) {
            Unsafe unsafe = ay.a;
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
                pzbVar = this;
            } else {
                pzbVar = this;
                if (unsafe.compareAndSwapInt(pzbVar, j, intVolatile, 1)) {
                    nr3 nr3Var = pzbVar.f;
                    if (nr3Var != null) {
                        nr3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = pzbVar;
        }
    }
}
