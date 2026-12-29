package defpackage;

import sun.misc.Unsafe;
public final class ri2 extends m26 {
    public final mc1 e;

    public ri2(mc1 mc1Var) {
        this.e = mc1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        w26 j = j();
        mc1 mc1Var = this.e;
        Throwable p = mc1Var.p(j);
        if (mc1Var.w()) {
            os3 os3Var = (os3) mc1Var.d;
            long j2 = os3.n;
            loop0: while (true) {
                Object objectVolatile = ny.a.getObjectVolatile(os3Var, j2);
                mv2 mv2Var = k6f.b;
                if (vy5.a(objectVolatile, mv2Var)) {
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(os3Var, os3.n, mv2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(os3Var, j2) == mv2Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = ny.a;
                        if (unsafe2.compareAndSwapObject(os3Var, os3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(os3Var, j2) == objectVolatile);
                }
            }
        }
        mc1Var.m(p);
        if (!mc1Var.w()) {
            mc1Var.n();
        }
    }
}
