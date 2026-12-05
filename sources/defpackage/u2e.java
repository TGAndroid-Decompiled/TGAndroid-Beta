package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class u2e {
    public static Object a(jv4 jv4Var) {
        long j;
        pr2 pr2Var;
        Thread currentThread = Thread.currentThread();
        gl2 gl2Var = gl2.b;
        a74 a = qyb.a();
        jz2 a2 = dme.a(y44.a, a, true);
        pe3 pe3Var = dr3.a;
        if (a2 != pe3Var && a2.get(gl2Var) == null) {
            a2 = a2.plus(pe3Var);
        }
        nl0 nl0Var = new nl0(a2, currentThread, a);
        nl0Var.R(uz2.a, nl0Var, jv4Var);
        a74 a74Var = nl0Var.f;
        if (a74Var != null) {
            int i = a74.f;
            a74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (a74Var != null) {
                    j = a74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (nl0Var.v() instanceof jt5) {
                    LockSupport.parkNanos(nl0Var, j);
                } else {
                    Object a3 = lnd.a(nl0Var.v());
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
                if (a74Var != null) {
                    int i2 = a74.f;
                    a74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        nl0Var.i(interruptedException);
        throw interruptedException;
    }
}
