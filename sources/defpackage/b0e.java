package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class b0e {
    public static Object a(gu4 gu4Var) {
        long j;
        br2 br2Var;
        Thread currentThread = Thread.currentThread();
        tk2 tk2Var = tk2.b;
        f64 a = cwb.a();
        qy2 a2 = mje.a(c44.a, a, true);
        wd3 wd3Var = hq3.a;
        if (a2 != wd3Var && a2.get(tk2Var) == null) {
            a2 = a2.plus(wd3Var);
        }
        al0 al0Var = new al0(a2, currentThread, a);
        al0Var.R(bz2.a, al0Var, gu4Var);
        f64 f64Var = al0Var.f;
        if (f64Var != null) {
            int i = f64.f;
            f64Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (f64Var != null) {
                    j = f64Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (al0Var.v() instanceof gs5) {
                    LockSupport.parkNanos(al0Var, j);
                } else {
                    Object a3 = skd.a(al0Var.v());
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
                if (f64Var != null) {
                    int i2 = f64.f;
                    f64Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        al0Var.i(interruptedException);
        throw interruptedException;
    }
}
