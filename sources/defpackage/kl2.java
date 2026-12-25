package defpackage;

import sun.misc.Unsafe;
public final class kl2 extends i86 {
    public final xd1 e;

    public kl2(xd1 xd1Var) {
        this.e = xd1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        s86 j = j();
        xd1 xd1Var = this.e;
        Throwable p = xd1Var.p(j);
        if (xd1Var.w()) {
            sv3 sv3Var = (sv3) xd1Var.d;
            long j2 = sv3.n;
            loop0: while (true) {
                Object objectVolatile = ez.a.getObjectVolatile(sv3Var, j2);
                a36 a36Var = nrc.b;
                if (n46.a(objectVolatile, a36Var)) {
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(sv3Var, sv3.n, a36Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(sv3Var, j2) == a36Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = ez.a;
                        if (unsafe2.compareAndSwapObject(sv3Var, sv3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(sv3Var, j2) == objectVolatile);
                }
            }
        }
        xd1Var.m(p);
        if (!xd1Var.w()) {
            xd1Var.n();
        }
    }
}
