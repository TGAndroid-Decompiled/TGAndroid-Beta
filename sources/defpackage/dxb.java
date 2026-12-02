package defpackage;

import sun.misc.Unsafe;
public final class dxb extends fz5 {
    public static final long h = qx.a.objectFieldOffset(dxb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public fr3 f;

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
            Unsafe unsafe = qx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            dxb dxbVar = this;
            if (unsafe.compareAndSwapInt(dxbVar, h, intVolatile, 2)) {
                dxbVar.e.interrupt();
                unsafe.putIntVolatile(dxbVar, j, 3);
                return;
            }
            this = dxbVar;
        }
    }

    public final void m() {
        dxb dxbVar;
        while (true) {
            Unsafe unsafe = qx.a;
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
                dxbVar = this;
            } else {
                dxbVar = this;
                if (unsafe.compareAndSwapInt(dxbVar, j, intVolatile, 1)) {
                    fr3 fr3Var = dxbVar.f;
                    if (fr3Var != null) {
                        fr3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = dxbVar;
        }
    }
}
