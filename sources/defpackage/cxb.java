package defpackage;

import sun.misc.Unsafe;
public final class cxb extends ez5 {
    public static final long h = qx.a.objectFieldOffset(cxb.class.getDeclaredField("_state$volatile"));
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
            cxb cxbVar = this;
            if (unsafe.compareAndSwapInt(cxbVar, h, intVolatile, 2)) {
                cxbVar.e.interrupt();
                unsafe.putIntVolatile(cxbVar, j, 3);
                return;
            }
            this = cxbVar;
        }
    }

    public final void m() {
        cxb cxbVar;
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
                cxbVar = this;
            } else {
                cxbVar = this;
                if (unsafe.compareAndSwapInt(cxbVar, j, intVolatile, 1)) {
                    fr3 fr3Var = cxbVar.f;
                    if (fr3Var != null) {
                        fr3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = cxbVar;
        }
    }
}
