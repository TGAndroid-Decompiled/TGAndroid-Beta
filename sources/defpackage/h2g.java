package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class h2g {
    public static Object a(k15 k15Var) {
        long j;
        ju2 ju2Var;
        Thread currentThread = Thread.currentThread();
        sr5 sr5Var = sr5.a;
        ub4 a = zud.a();
        c23 a2 = lmg.a(p94.a, a, true);
        di3 di3Var = rv3.a;
        if (a2 != di3Var && a2.get(sr5Var) == null) {
            a2 = a2.plus(di3Var);
        }
        mn0 mn0Var = new mn0(a2, currentThread, a);
        mn0Var.R(n23.a, mn0Var, k15Var);
        ub4 ub4Var = mn0Var.f;
        if (ub4Var != null) {
            int i = ub4.f;
            ub4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (ub4Var != null) {
                    j = ub4Var.l();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (mn0Var.v() instanceof n16) {
                    LockSupport.parkNanos(mn0Var, j);
                } else {
                    Object a3 = mmf.a(mn0Var.v());
                    if (a3 instanceof ju2) {
                        ju2Var = (ju2) a3;
                    } else {
                        ju2Var = null;
                    }
                    if (ju2Var == null) {
                        return a3;
                    }
                    throw ju2Var.a;
                }
            } finally {
                if (ub4Var != null) {
                    int i2 = ub4.f;
                    ub4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        mn0Var.i(interruptedException);
        throw interruptedException;
    }
}
