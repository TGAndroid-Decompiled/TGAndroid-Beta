package defpackage;

import sun.misc.Unsafe;
public class rj6 {
    public static final long a = ay.a.objectFieldOffset(rj6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new tj6(8, false);

    public final boolean a(Runnable runnable) {
        rj6 rj6Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = a;
            tj6 tj6Var = (tj6) unsafe.getObjectVolatile(this, j);
            int a2 = tj6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    rj6Var = this;
                } else {
                    return false;
                }
            } else {
                tj6 c = tj6Var.c();
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    rj6Var = this;
                    if (!unsafe2.compareAndSwapObject(rj6Var, a, tj6Var, c) && unsafe2.getObjectVolatile(rj6Var, j) == tj6Var) {
                        this = rj6Var;
                    }
                }
            }
            this = rj6Var;
        }
    }

    public final void b() {
        rj6 rj6Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = a;
            tj6 tj6Var = (tj6) unsafe.getObjectVolatile(this, j);
            if (tj6Var.b()) {
                return;
            }
            tj6 c = tj6Var.c();
            while (true) {
                rj6Var = this;
                if (!ay.a.compareAndSwapObject(rj6Var, a, tj6Var, c) && ay.a.getObjectVolatile(rj6Var, j) == tj6Var) {
                    this = rj6Var;
                }
            }
            this = rj6Var;
        }
    }

    public final int c() {
        tj6 tj6Var = (tj6) ay.a.getObjectVolatile(this, a);
        tj6Var.getClass();
        long longVolatile = ay.a.getLongVolatile(tj6Var, tj6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        rj6 rj6Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = a;
            tj6 tj6Var = (tj6) unsafe.getObjectVolatile(this, j);
            Object d = tj6Var.d();
            if (d != tj6.e) {
                return d;
            }
            tj6 c = tj6Var.c();
            while (true) {
                rj6Var = this;
                if (!ay.a.compareAndSwapObject(rj6Var, a, tj6Var, c) && ay.a.getObjectVolatile(rj6Var, j) == tj6Var) {
                    this = rj6Var;
                }
            }
            this = rj6Var;
        }
    }
}
