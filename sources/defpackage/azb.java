package defpackage;

import sun.misc.Unsafe;
public final class azb extends vz5 {
    public static final long h = wx.a.objectFieldOffset(azb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public lr3 f;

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
            Unsafe unsafe = wx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            azb azbVar = this;
            if (unsafe.compareAndSwapInt(azbVar, h, intVolatile, 2)) {
                azbVar.e.interrupt();
                unsafe.putIntVolatile(azbVar, j, 3);
                return;
            }
            this = azbVar;
        }
    }

    public final void m() {
        azb azbVar;
        while (true) {
            Unsafe unsafe = wx.a;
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
                azbVar = this;
            } else {
                azbVar = this;
                if (unsafe.compareAndSwapInt(azbVar, j, intVolatile, 1)) {
                    lr3 lr3Var = azbVar.f;
                    if (lr3Var != null) {
                        lr3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = azbVar;
        }
    }
}
