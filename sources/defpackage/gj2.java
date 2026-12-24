package defpackage;

import sun.misc.Unsafe;
public final class gj2 extends j26 {
    public final gc1 e;

    public gj2(gc1 gc1Var) {
        this.e = gc1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        t26 j = j();
        gc1 gc1Var = this.e;
        Throwable p = gc1Var.p(j);
        if (gc1Var.w()) {
            bs3 bs3Var = (bs3) gc1Var.d;
            long j2 = bs3.n;
            loop0: while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(bs3Var, j2);
                kf3 kf3Var = k88.b;
                if (ry5.a(objectVolatile, kf3Var)) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(bs3Var, bs3.n, kf3Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(bs3Var, j2) == kf3Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(bs3Var, bs3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(bs3Var, j2) == objectVolatile);
                }
            }
        }
        gc1Var.m(p);
        if (!gc1Var.w()) {
            gc1Var.n();
        }
    }
}
