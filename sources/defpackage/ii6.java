package defpackage;

import sun.misc.Unsafe;
public class ii6 {
    public static final long a = rx.a.objectFieldOffset(ii6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new ki6(8, false);

    public final boolean a(Runnable runnable) {
        ii6 ii6Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = a;
            ki6 ki6Var = (ki6) unsafe.getObjectVolatile(this, j);
            int a2 = ki6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    ii6Var = this;
                } else {
                    return false;
                }
            } else {
                ki6 c = ki6Var.c();
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    ii6Var = this;
                    if (!unsafe2.compareAndSwapObject(ii6Var, a, ki6Var, c) && unsafe2.getObjectVolatile(ii6Var, j) == ki6Var) {
                        this = ii6Var;
                    }
                }
            }
            this = ii6Var;
        }
    }

    public final void b() {
        ii6 ii6Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = a;
            ki6 ki6Var = (ki6) unsafe.getObjectVolatile(this, j);
            if (ki6Var.b()) {
                return;
            }
            ki6 c = ki6Var.c();
            while (true) {
                ii6Var = this;
                if (!rx.a.compareAndSwapObject(ii6Var, a, ki6Var, c) && rx.a.getObjectVolatile(ii6Var, j) == ki6Var) {
                    this = ii6Var;
                }
            }
            this = ii6Var;
        }
    }

    public final int c() {
        ki6 ki6Var = (ki6) rx.a.getObjectVolatile(this, a);
        ki6Var.getClass();
        long longVolatile = rx.a.getLongVolatile(ki6Var, ki6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        ii6 ii6Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = a;
            ki6 ki6Var = (ki6) unsafe.getObjectVolatile(this, j);
            Object d = ki6Var.d();
            if (d != ki6.e) {
                return d;
            }
            ki6 c = ki6Var.c();
            while (true) {
                ii6Var = this;
                if (!rx.a.compareAndSwapObject(ii6Var, a, ki6Var, c) && rx.a.getObjectVolatile(ii6Var, j) == ki6Var) {
                    this = ii6Var;
                }
            }
            this = ii6Var;
        }
    }
}
