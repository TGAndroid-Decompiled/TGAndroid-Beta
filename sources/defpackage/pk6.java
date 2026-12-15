package defpackage;

import sun.misc.Unsafe;
public class pk6 {
    public static final long a = cy.a.objectFieldOffset(pk6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new rk6(8, false);

    public final boolean a(Runnable runnable) {
        pk6 pk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            rk6 rk6Var = (rk6) unsafe.getObjectVolatile(this, j);
            int a2 = rk6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    pk6Var = this;
                } else {
                    return false;
                }
            } else {
                rk6 c = rk6Var.c();
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    pk6Var = this;
                    if (!unsafe2.compareAndSwapObject(pk6Var, a, rk6Var, c) && unsafe2.getObjectVolatile(pk6Var, j) == rk6Var) {
                        this = pk6Var;
                    }
                }
            }
            this = pk6Var;
        }
    }

    public final void b() {
        pk6 pk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            rk6 rk6Var = (rk6) unsafe.getObjectVolatile(this, j);
            if (rk6Var.b()) {
                return;
            }
            rk6 c = rk6Var.c();
            while (true) {
                pk6Var = this;
                if (!cy.a.compareAndSwapObject(pk6Var, a, rk6Var, c) && cy.a.getObjectVolatile(pk6Var, j) == rk6Var) {
                    this = pk6Var;
                }
            }
            this = pk6Var;
        }
    }

    public final int c() {
        rk6 rk6Var = (rk6) cy.a.getObjectVolatile(this, a);
        rk6Var.getClass();
        long longVolatile = cy.a.getLongVolatile(rk6Var, rk6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        pk6 pk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            rk6 rk6Var = (rk6) unsafe.getObjectVolatile(this, j);
            Object d = rk6Var.d();
            if (d != rk6.e) {
                return d;
            }
            rk6 c = rk6Var.c();
            while (true) {
                pk6Var = this;
                if (!cy.a.compareAndSwapObject(pk6Var, a, rk6Var, c) && cy.a.getObjectVolatile(pk6Var, j) == rk6Var) {
                    this = pk6Var;
                }
            }
            this = pk6Var;
        }
    }
}
