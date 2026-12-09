package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class s3e {
    public static Object a(tv4 tv4Var) {
        long j;
        yr2 yr2Var;
        Thread currentThread = Thread.currentThread();
        pl2 pl2Var = pl2.b;
        i74 a = rzb.a();
        tz2 a2 = cne.a(g54.a, a, true);
        af3 af3Var = lr3.a;
        if (a2 != af3Var && a2.get(pl2Var) == null) {
            a2 = a2.plus(af3Var);
        }
        yl0 yl0Var = new yl0(a2, currentThread, a);
        yl0Var.R(e03.a, yl0Var, tv4Var);
        i74 i74Var = yl0Var.f;
        if (i74Var != null) {
            int i = i74.f;
            i74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (i74Var != null) {
                    j = i74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (yl0Var.v() instanceof uu5) {
                    LockSupport.parkNanos(yl0Var, j);
                } else {
                    Object a3 = jod.a(yl0Var.v());
                    if (a3 instanceof yr2) {
                        yr2Var = (yr2) a3;
                    } else {
                        yr2Var = null;
                    }
                    if (yr2Var == null) {
                        return a3;
                    }
                    throw yr2Var.a;
                }
            } finally {
                if (i74Var != null) {
                    int i2 = i74.f;
                    i74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        yl0Var.i(interruptedException);
        throw interruptedException;
    }
}
