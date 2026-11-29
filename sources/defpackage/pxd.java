package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class pxd {
    public static Object a(kt4 kt4Var) {
        long j;
        er2 er2Var;
        Thread currentThread = Thread.currentThread();
        yk2 yk2Var = yk2.b;
        d64 a = fub.a();
        sy2 a2 = wge.a(z34.a, a, true);
        yd3 yd3Var = iq3.a;
        if (a2 != yd3Var && a2.get(yk2Var) == null) {
            a2 = a2.plus(yd3Var);
        }
        pl0 pl0Var = new pl0(a2, currentThread, a);
        pl0Var.R(dz2.a, pl0Var, kt4Var);
        d64 d64Var = pl0Var.f;
        if (d64Var != null) {
            int i = d64.f;
            d64Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (d64Var != null) {
                    j = d64Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (pl0Var.v() instanceof cr5) {
                    LockSupport.parkNanos(pl0Var, j);
                } else {
                    Object a3 = mid.a(pl0Var.v());
                    if (a3 instanceof er2) {
                        er2Var = (er2) a3;
                    } else {
                        er2Var = null;
                    }
                    if (er2Var == null) {
                        return a3;
                    }
                    throw er2Var.a;
                }
            } finally {
                if (d64Var != null) {
                    int i2 = d64.f;
                    d64Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pl0Var.i(interruptedException);
        throw interruptedException;
    }
}
