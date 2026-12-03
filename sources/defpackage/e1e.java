package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class e1e {
    public static Object a(bv4 bv4Var) {
        long j;
        pr2 pr2Var;
        Thread currentThread = Thread.currentThread();
        hl2 hl2Var = hl2.b;
        b74 a = zwb.a();
        kz2 a2 = oke.a(y44.a, a, true);
        qe3 qe3Var = dr3.a;
        if (a2 != qe3Var && a2.get(hl2Var) == null) {
            a2 = a2.plus(qe3Var);
        }
        nl0 nl0Var = new nl0(a2, currentThread, a);
        nl0Var.R(vz2.a, nl0Var, bv4Var);
        b74 b74Var = nl0Var.f;
        if (b74Var != null) {
            int i = b74.f;
            b74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (b74Var != null) {
                    j = b74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (nl0Var.v() instanceof ct5) {
                    LockSupport.parkNanos(nl0Var, j);
                } else {
                    Object a3 = vld.a(nl0Var.v());
                    if (a3 instanceof pr2) {
                        pr2Var = (pr2) a3;
                    } else {
                        pr2Var = null;
                    }
                    if (pr2Var == null) {
                        return a3;
                    }
                    throw pr2Var.a;
                }
            } finally {
                if (b74Var != null) {
                    int i2 = b74.f;
                    b74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        nl0Var.i(interruptedException);
        throw interruptedException;
    }
}
