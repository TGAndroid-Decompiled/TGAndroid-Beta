package defpackage;

import sun.misc.Unsafe;
public final class bye extends bz5 {
    public static final long h = jy.a.objectFieldOffset(bye.class.getDeclaredField("_state$volatile"));
    private volatile int _state$volatile;
    public final Thread e = Thread.currentThread();
    public er3 f;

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
            Unsafe unsafe = jy.a;
            long j = h;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1 && intVolatile != 2 && intVolatile != 3) {
                    n(intVolatile);
                    throw null;
                }
                return;
            }
            bye byeVar = this;
            if (unsafe.compareAndSwapInt(byeVar, h, intVolatile, 2)) {
                byeVar.e.interrupt();
                unsafe.putIntVolatile(byeVar, j, 3);
                return;
            }
            this = byeVar;
        }
    }

    public final void m() {
        bye byeVar;
        while (true) {
            Unsafe unsafe = jy.a;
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
                byeVar = this;
            } else {
                byeVar = this;
                if (unsafe.compareAndSwapInt(byeVar, j, intVolatile, 1)) {
                    er3 er3Var = byeVar.f;
                    if (er3Var != null) {
                        er3Var.dispose();
                        return;
                    }
                    return;
                }
            }
            this = byeVar;
        }
    }
}
