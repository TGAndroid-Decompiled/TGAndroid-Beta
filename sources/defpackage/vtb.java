package defpackage;

import sun.misc.Unsafe;
public final class vtb extends jw5 {
    public static final long h = ex.a.objectFieldOffset(vtb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public op3 f;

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
            vtb vtbVar = this;
            if (unsafe.compareAndSwapInt(vtbVar, h, intVolatile, 2)) {
                vtbVar.e.interrupt();
                unsafe.putIntVolatile(vtbVar, j, 3);
                return;
            }
            this = vtbVar;
        }
    }

    public final void m() {
        vtb vtbVar;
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
                vtbVar = this;
            } else {
                vtbVar = this;
                if (unsafe.compareAndSwapInt(vtbVar, j, intVolatile, 1)) {
                    op3 op3Var = vtbVar.f;
                    if (op3Var != null) {
                        op3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = vtbVar;
        }
    }
}
