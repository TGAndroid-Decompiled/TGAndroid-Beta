package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class d5e {
    public static Object a(ew4 ew4Var) {
        long j;
        js2 js2Var;
        Thread currentThread = Thread.currentThread();
        bm2 bm2Var = bm2.b;
        v74 a = d1c.a();
        d03 a2 = toe.a(s54.a, a, true);
        mf3 mf3Var = yr3.a;
        if (a2 != mf3Var && a2.get(bm2Var) == null) {
            a2 = a2.plus(mf3Var);
        }
        zl0 zl0Var = new zl0(a2, currentThread, a);
        zl0Var.R(o03.a, zl0Var, ew4Var);
        v74 v74Var = zl0Var.f;
        if (v74Var != null) {
            int i = v74.f;
            v74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (v74Var != null) {
                    j = v74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (zl0Var.v() instanceof ov5) {
                    LockSupport.parkNanos(zl0Var, j);
                } else {
                    Object a3 = upd.a(zl0Var.v());
                    if (a3 instanceof js2) {
                        js2Var = (js2) a3;
                    } else {
                        js2Var = null;
                    }
                    if (js2Var == null) {
                        return a3;
                    }
                    throw js2Var.a;
                }
            } finally {
                if (v74Var != null) {
                    int i2 = v74.f;
                    v74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        zl0Var.i(interruptedException);
        throw interruptedException;
    }
}
