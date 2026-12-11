package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class l3e {
    public static Object a(rv4 rv4Var) {
        long j;
        xr2 xr2Var;
        Thread currentThread = Thread.currentThread();
        pl2 pl2Var = pl2.b;
        h74 a = mzb.a();
        qz2 a2 = ume.a(e54.a, a, true);
        ye3 ye3Var = kr3.a;
        if (a2 != ye3Var && a2.get(pl2Var) == null) {
            a2 = a2.plus(ye3Var);
        }
        zl0 zl0Var = new zl0(a2, currentThread, a);
        zl0Var.R(b03.a, zl0Var, rv4Var);
        h74 h74Var = zl0Var.f;
        if (h74Var != null) {
            int i = h74.f;
            h74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (h74Var != null) {
                    j = h74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (zl0Var.v() instanceof tu5) {
                    LockSupport.parkNanos(zl0Var, j);
                } else {
                    Object a3 = cod.a(zl0Var.v());
                    if (a3 instanceof xr2) {
                        xr2Var = (xr2) a3;
                    } else {
                        xr2Var = null;
                    }
                    if (xr2Var == null) {
                        return a3;
                    }
                    throw xr2Var.a;
                }
            } finally {
                if (h74Var != null) {
                    int i2 = h74.f;
                    h74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        zl0Var.i(interruptedException);
        throw interruptedException;
    }
}
