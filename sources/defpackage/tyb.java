package defpackage;

import sun.misc.Unsafe;
public final class tyb extends qz5 {
    public static final long h = rx.a.objectFieldOffset(tyb.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public gr3 f;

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
            Unsafe unsafe = rx.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            tyb tybVar = this;
            if (unsafe.compareAndSwapInt(tybVar, h, intVolatile, 2)) {
                tybVar.e.interrupt();
                unsafe.putIntVolatile(tybVar, j, 3);
                return;
            }
            this = tybVar;
        }
    }

    public final void m() {
        tyb tybVar;
        while (true) {
            Unsafe unsafe = rx.a;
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
                tybVar = this;
            } else {
                tybVar = this;
                if (unsafe.compareAndSwapInt(tybVar, j, intVolatile, 1)) {
                    gr3 gr3Var = tybVar.f;
                    if (gr3Var != null) {
                        gr3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = tybVar;
        }
    }
}
