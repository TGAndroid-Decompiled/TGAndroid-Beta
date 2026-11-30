package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class bzd {
    public static Object a(kt4 kt4Var) {
        long j;
        iq2 iq2Var;
        Thread currentThread = Thread.currentThread();
        ak2 ak2Var = ak2.b;
        k54 a = avb.a();
        xx2 a2 = iie.a(g34.a, a, true);
        cd3 cd3Var = op3.a;
        if (a2 != cd3Var && a2.get(ak2Var) == null) {
            a2 = a2.plus(cd3Var);
        }
        pk0 pk0Var = new pk0(a2, currentThread, a);
        pk0Var.R(iy2.a, pk0Var, kt4Var);
        k54 k54Var = pk0Var.f;
        if (k54Var != null) {
            int i = k54.f;
            k54Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (k54Var != null) {
                    j = k54Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (pk0Var.v() instanceof kr5) {
                    LockSupport.parkNanos(pk0Var, j);
                } else {
                    Object a3 = sjd.a(pk0Var.v());
                    if (a3 instanceof iq2) {
                        iq2Var = (iq2) a3;
                    } else {
                        iq2Var = null;
                    }
                    if (iq2Var == null) {
                        return a3;
                    }
                    throw iq2Var.a;
                }
            } finally {
                if (k54Var != null) {
                    int i2 = k54.f;
                    k54Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        pk0Var.i(interruptedException);
        throw interruptedException;
    }
}
