package defpackage;

import sun.misc.Unsafe;
public final class dl2 extends d86 {
    public final td1 e;

    public dl2(td1 td1Var) {
        this.e = td1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        n86 j = j();
        td1 td1Var = this.e;
        Throwable p = td1Var.p(j);
        if (td1Var.w()) {
            ov3 ov3Var = (ov3) td1Var.d;
            long j2 = ov3.n;
            loop0: while (true) {
                Object objectVolatile = cz.a.getObjectVolatile(ov3Var, j2);
                dy2 dy2Var = ace.b;
                if (i46.a(objectVolatile, dy2Var)) {
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(ov3Var, ov3.n, dy2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ov3Var, j2) == dy2Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = cz.a;
                        if (unsafe2.compareAndSwapObject(ov3Var, ov3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ov3Var, j2) == objectVolatile);
                }
            }
        }
        td1Var.m(p);
        if (!td1Var.w()) {
            td1Var.n();
        }
    }
}
