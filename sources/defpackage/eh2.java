package defpackage;

import sun.misc.Unsafe;
public final class eh2 extends jw5 {
    public final xa1 e;

    public eh2(xa1 xa1Var) {
        this.e = xa1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        tw5 j = j();
        xa1 xa1Var = this.e;
        Throwable p = xa1Var.p(j);
        if (xa1Var.w()) {
            ip3 ip3Var = (ip3) xa1Var.d;
            long j2 = ip3.n;
            loop0: while (true) {
                Object objectVolatile = ex.a.getObjectVolatile(ip3Var, j2);
                px5 px5Var = iac.b;
                if (us5.a(objectVolatile, px5Var)) {
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(ip3Var, ip3.n, px5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ip3Var, j2) == px5Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = ex.a;
                        if (unsafe2.compareAndSwapObject(ip3Var, ip3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ip3Var, j2) == objectVolatile);
                }
            }
        }
        xa1Var.m(p);
        if (!xa1Var.w()) {
            xa1Var.n();
        }
    }
}
