package defpackage;

import sun.misc.Unsafe;
public class el6 {
    public static final long a = cy.a.objectFieldOffset(el6.class.getDeclaredField("_cur$volatile"));
    private volatile Object _cur$volatile = new gl6(8, false);

    public final boolean a(Runnable runnable) {
        el6 el6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            gl6 gl6Var = (gl6) unsafe.getObjectVolatile(this, j);
            int a2 = gl6Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 != 2) {
                    el6Var = this;
                } else {
                    return false;
                }
            } else {
                gl6 c = gl6Var.c();
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    el6Var = this;
                    if (!unsafe2.compareAndSwapObject(el6Var, a, gl6Var, c) && unsafe2.getObjectVolatile(el6Var, j) == gl6Var) {
                        this = el6Var;
                    }
                }
            }
            this = el6Var;
        }
    }

    public final void b() {
        el6 el6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            gl6 gl6Var = (gl6) unsafe.getObjectVolatile(this, j);
            if (gl6Var.b()) {
                return;
            }
            gl6 c = gl6Var.c();
            while (true) {
                el6Var = this;
                if (!cy.a.compareAndSwapObject(el6Var, a, gl6Var, c) && cy.a.getObjectVolatile(el6Var, j) == gl6Var) {
                    this = el6Var;
                }
            }
            this = el6Var;
        }
    }

    public final int c() {
        gl6 gl6Var = (gl6) cy.a.getObjectVolatile(this, a);
        gl6Var.getClass();
        long longVolatile = cy.a.getLongVolatile(gl6Var, gl6.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        el6 el6Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = a;
            gl6 gl6Var = (gl6) unsafe.getObjectVolatile(this, j);
            Object d = gl6Var.d();
            if (d != gl6.e) {
                return d;
            }
            gl6 c = gl6Var.c();
            while (true) {
                el6Var = this;
                if (!cy.a.compareAndSwapObject(el6Var, a, gl6Var, c) && cy.a.getObjectVolatile(el6Var, j) == gl6Var) {
                    this = el6Var;
                }
            }
            this = el6Var;
        }
    }
}
