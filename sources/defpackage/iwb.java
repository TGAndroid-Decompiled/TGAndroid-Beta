package defpackage;

import sun.misc.Unsafe;
public final class iwb extends ly5 {
    public static final long h = dx.a.objectFieldOffset(iwb.class.getDeclaredField("_state$volatile"));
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
            iwb iwbVar = this;
            if (unsafe.compareAndSwapInt(iwbVar, h, intVolatile, 2)) {
                iwbVar.e.interrupt();
                unsafe.putIntVolatile(iwbVar, j, 3);
                return;
            }
            this = iwbVar;
        }
    }

    public final void m() {
        iwb iwbVar;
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
                iwbVar = this;
            } else {
                iwbVar = this;
                if (unsafe.compareAndSwapInt(iwbVar, j, intVolatile, 1)) {
                    lq3 lq3Var = iwbVar.f;
                    if (lq3Var != null) {
                        lq3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = iwbVar;
        }
    }
}
