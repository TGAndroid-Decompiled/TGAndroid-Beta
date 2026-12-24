package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class s8e {
    public static Object a(ow4 ow4Var) {
        long j;
        hs2 hs2Var;
        Thread currentThread = Thread.currentThread();
        bm2 bm2Var = bm2.b;
        v74 a = y3c.a();
        a03 a2 = ese.a(t54.a, a, true);
        if3 if3Var = es3.a;
        if (a2 != if3Var && a2.get(bm2Var) == null) {
            a2 = a2.plus(if3Var);
        }
        yl0 yl0Var = new yl0(a2, currentThread, a);
        yl0Var.R(l03.a, yl0Var, ow4Var);
        v74 v74Var = yl0Var.f;
        if (v74Var != null) {
            int i = v74.f;
            v74Var.h(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (v74Var != null) {
                    j = v74Var.i();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (yl0Var.v() instanceof dw5) {
                    LockSupport.parkNanos(yl0Var, j);
                } else {
                    Object a3 = ltd.a(yl0Var.v());
                    if (a3 instanceof hs2) {
                        hs2Var = (hs2) a3;
                    } else {
                        hs2Var = null;
                    }
                    if (hs2Var == null) {
                        return a3;
                    }
                    throw hs2Var.a;
                }
            } finally {
                if (v74Var != null) {
                    int i2 = v74.f;
                    v74Var.g(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        yl0Var.i(interruptedException);
        throw interruptedException;
    }
}
