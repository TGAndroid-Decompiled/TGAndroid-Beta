package defpackage;

import sun.misc.Unsafe;
public class vf6 {
    public static final long a = fy.a.objectFieldOffset(vf6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new xf6(8, false);

    public final boolean a(Runnable runnable) {
        vf6 vf6Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = a;
            xf6 xf6Var = (xf6) unsafe.getObjectVolatile(this, j);
            int a2 = xf6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    vf6Var = this;
                } else {
                    return false;
                }
            } else {
                xf6 c = xf6Var.c();
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    vf6Var = this;
                    if (!unsafe2.compareAndSwapObject(vf6Var, a, xf6Var, c) && unsafe2.getObjectVolatile(vf6Var, j) == xf6Var) {
                        this = vf6Var;
                    }
                }
            }
            this = vf6Var;
        }
    }

    public final void b() {
        vf6 vf6Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = a;
            xf6 xf6Var = (xf6) unsafe.getObjectVolatile(this, j);
            if (xf6Var.b()) {
                return;
            }
            xf6 c = xf6Var.c();
            while (true) {
                vf6Var = this;
                if (!fy.a.compareAndSwapObject(vf6Var, a, xf6Var, c) && fy.a.getObjectVolatile(vf6Var, j) == xf6Var) {
                    this = vf6Var;
                }
            }
            this = vf6Var;
        }
    }

    public final int c() {
        xf6 xf6Var = (xf6) fy.a.getObjectVolatile(this, a);
        xf6Var.getClass();
        long longVolatile = fy.a.getLongVolatile(xf6Var, xf6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        vf6 vf6Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = a;
            xf6 xf6Var = (xf6) unsafe.getObjectVolatile(this, j);
            Object d = xf6Var.d();
            if (d != xf6.e) {
                return d;
            }
            xf6 c = xf6Var.c();
            while (true) {
                vf6Var = this;
                if (!fy.a.compareAndSwapObject(vf6Var, a, xf6Var, c) && fy.a.getObjectVolatile(vf6Var, j) == xf6Var) {
                    this = vf6Var;
                }
            }
            this = vf6Var;
        }
    }
}
