package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class f1e {
    public static Object a(av4 av4Var) {
        long j;
        or2 or2Var;
        Thread currentThread = Thread.currentThread();
        gl2 gl2Var = gl2.b;
        a74 a = axb.a();
        jz2 a2 = pke.a(x44.a, a, true);
        pe3 pe3Var = cr3.a;
        if (a2 != pe3Var && a2.get(gl2Var) == null) {
            a2 = a2.plus(pe3Var);
        }
        ml0 ml0Var = new ml0(a2, currentThread, a);
        ml0Var.R(uz2.a, ml0Var, av4Var);
        a74 a74Var = ml0Var.f;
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
                if (ml0Var.v() instanceof bt5) {
                    LockSupport.parkNanos(ml0Var, j);
                } else {
                    Object a3 = wld.a(ml0Var.v());
                    if (a3 instanceof or2) {
                        or2Var = (or2) a3;
                    } else {
                        or2Var = null;
                    }
                    if (or2Var == null) {
                        return a3;
                    }
                    throw or2Var.a;
                }
            } finally {
                if (a74Var != null) {
                    int i2 = a74.f;
                    a74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        ml0Var.i(interruptedException);
        throw interruptedException;
    }
}
