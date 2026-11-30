package defpackage;

import sun.misc.Unsafe;
public class fg6 {
    public static final long a = ex.a.objectFieldOffset(fg6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new hg6(8, false);

    public final boolean a(Runnable runnable) {
        fg6 fg6Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = a;
            hg6 hg6Var = (hg6) unsafe.getObjectVolatile(this, j);
            int a2 = hg6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    fg6Var = this;
                } else {
                    return false;
                }
            } else {
                hg6 c = hg6Var.c();
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    fg6Var = this;
                    if (!unsafe2.compareAndSwapObject(fg6Var, a, hg6Var, c) && unsafe2.getObjectVolatile(fg6Var, j) == hg6Var) {
                        this = fg6Var;
                    }
                }
            }
            this = fg6Var;
        }
    }

    public final void b() {
        fg6 fg6Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = a;
            hg6 hg6Var = (hg6) unsafe.getObjectVolatile(this, j);
            if (hg6Var.b()) {
                return;
            }
            hg6 c = hg6Var.c();
            while (true) {
                fg6Var = this;
                if (!ex.a.compareAndSwapObject(fg6Var, a, hg6Var, c) && ex.a.getObjectVolatile(fg6Var, j) == hg6Var) {
                    this = fg6Var;
                }
            }
            this = fg6Var;
        }
    }

    public final int c() {
        hg6 hg6Var = (hg6) ex.a.getObjectVolatile(this, a);
        hg6Var.getClass();
        long longVolatile = ex.a.getLongVolatile(hg6Var, hg6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        fg6 fg6Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = a;
            hg6 hg6Var = (hg6) unsafe.getObjectVolatile(this, j);
            Object d = hg6Var.d();
            if (d != hg6.e) {
                return d;
            }
            hg6 c = hg6Var.c();
            while (true) {
                fg6Var = this;
                if (!ex.a.compareAndSwapObject(fg6Var, a, hg6Var, c) && ex.a.getObjectVolatile(fg6Var, j) == hg6Var) {
                    this = fg6Var;
                }
            }
            this = fg6Var;
        }
    }
}
