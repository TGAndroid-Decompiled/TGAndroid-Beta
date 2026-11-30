package defpackage;

import sun.misc.Unsafe;
public final class dvb extends mx5 {
    public static final long h = ex.a.objectFieldOffset(dvb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public rp3 f;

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
            Unsafe unsafe = ex.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            dvb dvbVar = this;
            if (unsafe.compareAndSwapInt(dvbVar, h, intVolatile, 2)) {
                dvbVar.e.interrupt();
                unsafe.putIntVolatile(dvbVar, j, 3);
                return;
            }
            this = dvbVar;
        }
    }

    public final void m() {
        dvb dvbVar;
        while (true) {
            Unsafe unsafe = ex.a;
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
                dvbVar = this;
            } else {
                dvbVar = this;
                if (unsafe.compareAndSwapInt(dvbVar, j, intVolatile, 1)) {
                    rp3 rp3Var = dvbVar.f;
                    if (rp3Var != null) {
                        rp3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = dvbVar;
        }
    }
}
