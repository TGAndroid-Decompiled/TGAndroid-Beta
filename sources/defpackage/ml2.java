package defpackage;

import sun.misc.Unsafe;
public final class ml2 extends l86 {
    public final zd1 e;

    public ml2(zd1 zd1Var) {
        this.e = zd1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        v86 j = j();
        zd1 zd1Var = this.e;
        Throwable p = zd1Var.p(j);
        if (zd1Var.w()) {
            uv3 uv3Var = (uv3) zd1Var.d;
            long j2 = uv3.n;
            loop0: while (true) {
                Object objectVolatile = ez.a.getObjectVolatile(uv3Var, j2);
                e36 e36Var = we8.b;
                if (q46.a(objectVolatile, e36Var)) {
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(uv3Var, uv3.n, e36Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(uv3Var, j2) == e36Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = ez.a;
                        if (unsafe2.compareAndSwapObject(uv3Var, uv3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(uv3Var, j2) == objectVolatile);
                }
            }
        }
        zd1Var.m(p);
        if (!zd1Var.w()) {
            zd1Var.n();
        }
    }
}
