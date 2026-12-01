package defpackage;

import sun.misc.Unsafe;
public class dh6 {
    public static final long a = dx.a.objectFieldOffset(dh6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new fh6(8, false);

    public final boolean a(Runnable runnable) {
        dh6 dh6Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = a;
            fh6 fh6Var = (fh6) unsafe.getObjectVolatile(this, j);
            int a2 = fh6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    dh6Var = this;
                } else {
                    return false;
                }
            } else {
                fh6 c = fh6Var.c();
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    dh6Var = this;
                    if (!unsafe2.compareAndSwapObject(dh6Var, a, fh6Var, c) && unsafe2.getObjectVolatile(dh6Var, j) == fh6Var) {
                        this = dh6Var;
                    }
                }
            }
            this = dh6Var;
        }
    }

    public final void b() {
        dh6 dh6Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = a;
            fh6 fh6Var = (fh6) unsafe.getObjectVolatile(this, j);
            if (fh6Var.b()) {
                return;
            }
            fh6 c = fh6Var.c();
            while (true) {
                dh6Var = this;
                if (!dx.a.compareAndSwapObject(dh6Var, a, fh6Var, c) && dx.a.getObjectVolatile(dh6Var, j) == fh6Var) {
                    this = dh6Var;
                }
            }
            this = dh6Var;
        }
    }

    public final int c() {
        fh6 fh6Var = (fh6) dx.a.getObjectVolatile(this, a);
        fh6Var.getClass();
        long longVolatile = dx.a.getLongVolatile(fh6Var, fh6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        dh6 dh6Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = a;
            fh6 fh6Var = (fh6) unsafe.getObjectVolatile(this, j);
            Object d = fh6Var.d();
            if (d != fh6.e) {
                return d;
            }
            fh6 c = fh6Var.c();
            while (true) {
                dh6Var = this;
                if (!dx.a.compareAndSwapObject(dh6Var, a, fh6Var, c) && dx.a.getObjectVolatile(dh6Var, j) == fh6Var) {
                    this = dh6Var;
                }
            }
            this = dh6Var;
        }
    }
}
