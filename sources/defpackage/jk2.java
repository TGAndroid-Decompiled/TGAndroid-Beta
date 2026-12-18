package defpackage;

import sun.misc.Unsafe;
public final class jk2 extends d76 {
    public final ad1 e;

    public jk2(ad1 ad1Var) {
        this.e = ad1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        n76 j = j();
        ad1 ad1Var = this.e;
        Throwable p = ad1Var.p(j);
        if (ad1Var.w()) {
            nu3 nu3Var = (nu3) ad1Var.d;
            long j2 = nu3.n;
            loop0: while (true) {
                Object objectVolatile = ey.a.getObjectVolatile(nu3Var, j2);
                cv3 cv3Var = hd8.b;
                if (j36.a(objectVolatile, cv3Var)) {
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(nu3Var, nu3.n, cv3Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(nu3Var, j2) == cv3Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = ey.a;
                        if (unsafe2.compareAndSwapObject(nu3Var, nu3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(nu3Var, j2) == objectVolatile);
                }
            }
        }
        ad1Var.m(p);
        if (!ad1Var.w()) {
            ad1Var.n();
        }
    }
}
