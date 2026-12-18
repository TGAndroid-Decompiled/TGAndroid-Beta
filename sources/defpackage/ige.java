package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class ige {
    public static Object a(l05 l05Var) {
        long j;
        ot2 ot2Var;
        Thread currentThread = Thread.currentThread();
        uq5 uq5Var = uq5.a;
        ua4 a = t9c.a();
        i13 a2 = l0f.a(o84.a, a, true);
        ih3 ih3Var = qu3.a;
        if (a2 != ih3Var && a2.get(uq5Var) == null) {
            a2 = a2.plus(ih3Var);
        }
        pm0 pm0Var = new pm0(a2, currentThread, a);
        pm0Var.R(t13.a, pm0Var, l05Var);
        ua4 ua4Var = pm0Var.f;
        if (ua4Var != null) {
            int i = ua4.f;
            ua4Var.i(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (ua4Var != null) {
                    j = ua4Var.k();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (pm0Var.v() instanceof o06) {
                    LockSupport.parkNanos(pm0Var, j);
                } else {
                    Object a3 = q0e.a(pm0Var.v());
                    if (a3 instanceof ot2) {
                        ot2Var = (ot2) a3;
                    } else {
                        ot2Var = null;
                    }
                    if (ot2Var == null) {
                        return a3;
                    }
                    throw ot2Var.a;
                }
            } finally {
                if (ua4Var != null) {
                    int i2 = ua4.f;
                    ua4Var.h(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pm0Var.i(interruptedException);
        throw interruptedException;
    }
}
