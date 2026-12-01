package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class e0e {
    public static Object a(hu4 hu4Var) {
        long j;
        br2 br2Var;
        Thread currentThread = Thread.currentThread();
        tk2 tk2Var = tk2.b;
        g64 a = fwb.a();
        qy2 a2 = pje.a(d44.a, a, true);
        wd3 wd3Var = iq3.a;
        if (a2 != wd3Var && a2.get(tk2Var) == null) {
            a2 = a2.plus(wd3Var);
        }
        al0 al0Var = new al0(a2, currentThread, a);
        al0Var.R(bz2.a, al0Var, hu4Var);
        g64 g64Var = al0Var.f;
        if (g64Var != null) {
            int i = g64.f;
            g64Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (g64Var != null) {
                    j = g64Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (al0Var.v() instanceof hs5) {
                    LockSupport.parkNanos(al0Var, j);
                } else {
                    Object a3 = vkd.a(al0Var.v());
                    if (a3 instanceof br2) {
                        br2Var = (br2) a3;
                    } else {
                        br2Var = null;
                    }
                    if (br2Var == null) {
                        return a3;
                    }
                    throw br2Var.a;
                }
            } finally {
                if (g64Var != null) {
                    int i2 = g64.f;
                    g64Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        al0Var.i(interruptedException);
        throw interruptedException;
    }
}
