package defpackage;

import sun.misc.Unsafe;
public class qk6 {
    public static final long a = cy.a.objectFieldOffset(qk6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new sk6(8, false);

    public final boolean a(Runnable runnable) {
        qk6 qk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            sk6 sk6Var = (sk6) unsafe.getObjectVolatile(this, j);
            int a2 = sk6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    qk6Var = this;
                } else {
                    return false;
                }
            } else {
                sk6 c = sk6Var.c();
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    qk6Var = this;
                    if (!unsafe2.compareAndSwapObject(qk6Var, a, sk6Var, c) && unsafe2.getObjectVolatile(qk6Var, j) == sk6Var) {
                        this = qk6Var;
                    }
                }
            }
            this = qk6Var;
        }
    }

    public final void b() {
        qk6 qk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            sk6 sk6Var = (sk6) unsafe.getObjectVolatile(this, j);
            if (sk6Var.b()) {
                return;
            }
            sk6 c = sk6Var.c();
            while (true) {
                qk6Var = this;
                if (!cy.a.compareAndSwapObject(qk6Var, a, sk6Var, c) && cy.a.getObjectVolatile(qk6Var, j) == sk6Var) {
                    this = qk6Var;
                }
            }
            this = qk6Var;
        }
    }

    public final int c() {
        sk6 sk6Var = (sk6) cy.a.getObjectVolatile(this, a);
        sk6Var.getClass();
        long longVolatile = cy.a.getLongVolatile(sk6Var, sk6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        qk6 qk6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            sk6 sk6Var = (sk6) unsafe.getObjectVolatile(this, j);
            Object d = sk6Var.d();
            if (d != sk6.e) {
                return d;
            }
            sk6 c = sk6Var.c();
            while (true) {
                qk6Var = this;
                if (!cy.a.compareAndSwapObject(qk6Var, a, sk6Var, c) && cy.a.getObjectVolatile(qk6Var, j) == sk6Var) {
                    this = qk6Var;
                }
            }
            this = qk6Var;
        }
    }
}
