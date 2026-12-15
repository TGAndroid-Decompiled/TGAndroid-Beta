package defpackage;

import sun.misc.Unsafe;
public class nk6 {
    public static final long a = cy.a.objectFieldOffset(nk6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new pk6(8, false);

    public final boolean a(Runnable runnable) {
        nk6 nk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            pk6 pk6Var = (pk6) unsafe.getObjectVolatile(this, j);
            int a2 = pk6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    nk6Var = this;
                } else {
                    return false;
                }
            } else {
                pk6 c = pk6Var.c();
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    nk6Var = this;
                    if (!unsafe2.compareAndSwapObject(nk6Var, a, pk6Var, c) && unsafe2.getObjectVolatile(nk6Var, j) == pk6Var) {
                        this = nk6Var;
                    }
                }
            }
            this = nk6Var;
        }
    }

    public final void b() {
        nk6 nk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            pk6 pk6Var = (pk6) unsafe.getObjectVolatile(this, j);
            if (pk6Var.b()) {
                return;
            }
            pk6 c = pk6Var.c();
            while (true) {
                nk6Var = this;
                if (!cy.a.compareAndSwapObject(nk6Var, a, pk6Var, c) && cy.a.getObjectVolatile(nk6Var, j) == pk6Var) {
                    this = nk6Var;
                }
            }
            this = nk6Var;
        }
    }

    public final int c() {
        pk6 pk6Var = (pk6) cy.a.getObjectVolatile(this, a);
        pk6Var.getClass();
        long longVolatile = cy.a.getLongVolatile(pk6Var, pk6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        nk6 nk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            pk6 pk6Var = (pk6) unsafe.getObjectVolatile(this, j);
            Object d = pk6Var.d();
            if (d != pk6.e) {
                return d;
            }
            pk6 c = pk6Var.c();
            while (true) {
                nk6Var = this;
                if (!cy.a.compareAndSwapObject(nk6Var, a, pk6Var, c) && cy.a.getObjectVolatile(nk6Var, j) == pk6Var) {
                    this = nk6Var;
                }
            }
            this = nk6Var;
        }
    }
}
