package defpackage;

import sun.misc.Unsafe;
public final class gj2 extends v16 {
    public final jc1 e;

    public gj2(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        f26 j = j();
        jc1 jc1Var = this.e;
        Throwable p = jc1Var.p(j);
        if (jc1Var.w()) {
            xr3 xr3Var = (xr3) jc1Var.d;
            long j2 = xr3.n;
            loop0: while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(xr3Var, j2);
                yk9 yk9Var = vhc.b;
                if (dy5.a(objectVolatile, yk9Var)) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(xr3Var, xr3.n, yk9Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(xr3Var, j2) == yk9Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(xr3Var, xr3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(xr3Var, j2) == objectVolatile);
                }
            }
        }
        jc1Var.m(p);
        if (!jc1Var.w()) {
            jc1Var.n();
        }
    }
}
