package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class v4h {
    public static Object a(vu4 vu4Var) {
        long j;
        fq2 fq2Var;
        Thread currentThread = Thread.currentThread();
        bj5 bj5Var = bj5.b;
        f64 a = yxe.a();
        ux2 a2 = sqh.a(c44.a, a, true);
        sd3 sd3Var = br3.a;
        if (a2 != sd3Var && a2.get(bj5Var) == null) {
            a2 = a2.plus(sd3Var);
        }
        km0 km0Var = new km0(a2, currentThread, a);
        km0Var.R(fy2.a, km0Var, vu4Var);
        f64 f64Var = km0Var.f;
        if (f64Var != null) {
            int i = f64.f;
            f64Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (f64Var != null) {
                    j = f64Var.l();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (km0Var.v() instanceof ps5) {
                    LockSupport.parkNanos(km0Var, j);
                } else {
                    Object a3 = hog.a(km0Var.v());
                    if (a3 instanceof fq2) {
                        fq2Var = (fq2) a3;
                    } else {
                        fq2Var = null;
                    }
                    if (fq2Var == null) {
                        return a3;
                    }
                    throw fq2Var.a;
                }
            } finally {
                if (f64Var != null) {
                    int i2 = f64.f;
                    f64Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        km0Var.i(interruptedException);
        throw interruptedException;
    }
}
