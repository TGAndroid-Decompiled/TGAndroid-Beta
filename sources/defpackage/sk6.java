package defpackage;

import sun.misc.Unsafe;
public class sk6 {
    public static final long a = ny.a.objectFieldOffset(sk6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new uk6(8, false);

    public final boolean a(Runnable runnable) {
        sk6 sk6Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = a;
            uk6 uk6Var = (uk6) unsafe.getObjectVolatile(this, j);
            int a2 = uk6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    sk6Var = this;
                } else {
                    return false;
                }
            } else {
                uk6 c = uk6Var.c();
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    sk6Var = this;
                    if (!unsafe2.compareAndSwapObject(sk6Var, a, uk6Var, c) && unsafe2.getObjectVolatile(sk6Var, j) == uk6Var) {
                        this = sk6Var;
                    }
                }
            }
            this = sk6Var;
        }
    }

    public final void b() {
        sk6 sk6Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = a;
            uk6 uk6Var = (uk6) unsafe.getObjectVolatile(this, j);
            if (uk6Var.b()) {
                return;
            }
            uk6 c = uk6Var.c();
            while (true) {
                sk6Var = this;
                if (!ny.a.compareAndSwapObject(sk6Var, a, uk6Var, c) && ny.a.getObjectVolatile(sk6Var, j) == uk6Var) {
                    this = sk6Var;
                }
            }
            this = sk6Var;
        }
    }

    public final int c() {
        uk6 uk6Var = (uk6) ny.a.getObjectVolatile(this, a);
        uk6Var.getClass();
        long longVolatile = ny.a.getLongVolatile(uk6Var, uk6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        sk6 sk6Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = a;
            uk6 uk6Var = (uk6) unsafe.getObjectVolatile(this, j);
            Object d = uk6Var.d();
            if (d != uk6.e) {
                return d;
            }
            uk6 c = uk6Var.c();
            while (true) {
                sk6Var = this;
                if (!ny.a.compareAndSwapObject(sk6Var, a, uk6Var, c) && ny.a.getObjectVolatile(sk6Var, j) == uk6Var) {
                    this = sk6Var;
                }
            }
            this = sk6Var;
        }
    }
}
