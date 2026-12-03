package defpackage;

import sun.misc.Unsafe;
public final class mi2 extends gz5 {
    public final wb1 e;

    public mi2(wb1 wb1Var) {
        this.e = wb1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        qz5 j = j();
        wb1 wb1Var = this.e;
        Throwable p = wb1Var.p(j);
        if (wb1Var.w()) {
            ar3 ar3Var = (ar3) wb1Var.d;
            long j2 = ar3.n;
            loop0: while (true) {
                Object objectVolatile = rx.a.getObjectVolatile(ar3Var, j2);
                ju5 ju5Var = rdc.b;
                if (qv5.a(objectVolatile, ju5Var)) {
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(ar3Var, ar3.n, ju5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ar3Var, j2) == ju5Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = rx.a;
                        if (unsafe2.compareAndSwapObject(ar3Var, ar3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ar3Var, j2) == objectVolatile);
                }
            }
        }
        wb1Var.m(p);
        if (!wb1Var.w()) {
            wb1Var.n();
        }
    }
}
