package defpackage;

import sun.misc.Unsafe;
public final class ui2 extends z06 {
    public final gc1 e;

    public ui2(gc1 gc1Var) {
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
        j16 j = j();
        gc1 gc1Var = this.e;
        Throwable p = gc1Var.p(j);
        if (gc1Var.w()) {
            ir3 ir3Var = (ir3) gc1Var.d;
            long j2 = ir3.n;
            loop0: while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(ir3Var, j2);
                sv2 sv2Var = hgc.b;
                if (hx5.a(objectVolatile, sv2Var)) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(ir3Var, ir3.n, sv2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ir3Var, j2) == sv2Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(ir3Var, ir3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ir3Var, j2) == objectVolatile);
                }
            }
        }
        gc1Var.m(p);
        if (!gc1Var.w()) {
            gc1Var.n();
        }
    }
}
