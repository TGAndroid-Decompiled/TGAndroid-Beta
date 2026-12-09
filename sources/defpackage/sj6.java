package defpackage;

import sun.misc.Unsafe;
public class sj6 {
    public static final long a = cy.a.objectFieldOffset(sj6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new uj6(8, false);

    public final boolean a(Runnable runnable) {
        sj6 sj6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            uj6 uj6Var = (uj6) unsafe.getObjectVolatile(this, j);
            int a2 = uj6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    sj6Var = this;
                } else {
                    return false;
                }
            } else {
                uj6 c = uj6Var.c();
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    sj6Var = this;
                    if (!unsafe2.compareAndSwapObject(sj6Var, a, uj6Var, c) && unsafe2.getObjectVolatile(sj6Var, j) == uj6Var) {
                        this = sj6Var;
                    }
                }
            }
            this = sj6Var;
        }
    }

    public final void b() {
        sj6 sj6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            uj6 uj6Var = (uj6) unsafe.getObjectVolatile(this, j);
            if (uj6Var.b()) {
                return;
            }
            uj6 c = uj6Var.c();
            while (true) {
                sj6Var = this;
                if (!cy.a.compareAndSwapObject(sj6Var, a, uj6Var, c) && cy.a.getObjectVolatile(sj6Var, j) == uj6Var) {
                    this = sj6Var;
                }
            }
            this = sj6Var;
        }
    }

    public final int c() {
        uj6 uj6Var = (uj6) cy.a.getObjectVolatile(this, a);
        uj6Var.getClass();
        long longVolatile = cy.a.getLongVolatile(uj6Var, uj6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        sj6 sj6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            uj6 uj6Var = (uj6) unsafe.getObjectVolatile(this, j);
            Object d = uj6Var.d();
            if (d != uj6.e) {
                return d;
            }
            uj6 c = uj6Var.c();
            while (true) {
                sj6Var = this;
                if (!cy.a.compareAndSwapObject(sj6Var, a, uj6Var, c) && cy.a.getObjectVolatile(sj6Var, j) == uj6Var) {
                    this = sj6Var;
                }
            }
            this = sj6Var;
        }
    }
}
