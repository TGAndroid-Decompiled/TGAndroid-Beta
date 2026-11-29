package defpackage;

import sun.misc.Unsafe;
public final class di2 extends ex5 {
    public final xb1 e;

    public di2(xb1 xb1Var) {
        this.e = xb1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        ox5 j = j();
        xb1 xb1Var = this.e;
        Throwable p = xb1Var.p(j);
        if (xb1Var.w()) {
            fq3 fq3Var = (fq3) xb1Var.d;
            long j2 = fq3.n;
            loop0: while (true) {
                Object objectVolatile = fy.a.getObjectVolatile(fq3Var, j2);
                ky5 ky5Var = tac.b;
                if (pt5.a(objectVolatile, ky5Var)) {
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(fq3Var, fq3.n, ky5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(fq3Var, j2) == ky5Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = fy.a;
                        if (unsafe2.compareAndSwapObject(fq3Var, fq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(fq3Var, j2) == objectVolatile);
                }
            }
        }
        xb1Var.m(p);
        if (!xb1Var.w()) {
            xb1Var.n();
        }
    }
}
