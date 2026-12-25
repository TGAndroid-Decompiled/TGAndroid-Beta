package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class she {
    public static Object a(o15 o15Var) {
        long j;
        pu2 pu2Var;
        Thread currentThread = Thread.currentThread();
        xr5 xr5Var = xr5.a;
        zb4 a = mac.a();
        i23 a2 = w1f.a(t94.a, a, true);
        ki3 ki3Var = vv3.a;
        if (a2 != ki3Var && a2.get(xr5Var) == null) {
            a2 = a2.plus(ki3Var);
        }
        pn0 pn0Var = new pn0(a2, currentThread, a);
        pn0Var.R(t23.a, pn0Var, o15Var);
        zb4 zb4Var = pn0Var.f;
        if (zb4Var != null) {
            int i = zb4.f;
            zb4Var.j(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (zb4Var != null) {
                    j = zb4Var.l();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (pn0Var.v() instanceof r16) {
                    LockSupport.parkNanos(pn0Var, j);
                } else {
                    Object a3 = w1e.a(pn0Var.v());
                    if (a3 instanceof pu2) {
                        pu2Var = (pu2) a3;
                    } else {
                        pu2Var = null;
                    }
                    if (pu2Var == null) {
                        return a3;
                    }
                    throw pu2Var.a;
                }
            } finally {
                if (zb4Var != null) {
                    int i2 = zb4.f;
                    zb4Var.i(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pn0Var.i(interruptedException);
        throw interruptedException;
    }
}
