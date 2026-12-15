package defpackage;

import java.util.concurrent.locks.LockSupport;
public abstract class r5e {
    public static Object a(jw4 jw4Var) {
        long j;
        js2 js2Var;
        Thread currentThread = Thread.currentThread();
        bm2 bm2Var = bm2.b;
        y74 a = o1c.a();
        d03 a2 = hpe.a(v54.a, a, true);
        mf3 mf3Var = bs3.a;
        if (a2 != mf3Var && a2.get(bm2Var) == null) {
            a2 = a2.plus(mf3Var);
        }
        zl0 zl0Var = new zl0(a2, currentThread, a);
        zl0Var.R(o03.a, zl0Var, jw4Var);
        y74 y74Var = zl0Var.f;
        if (y74Var != null) {
            int i = y74.f;
            y74Var.g(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (y74Var != null) {
                    j = y74Var.h();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (zl0Var.v() instanceof tv5) {
                    LockSupport.parkNanos(zl0Var, j);
                } else {
                    Object a3 = iqd.a(zl0Var.v());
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
                if (y74Var != null) {
                    int i2 = y74.f;
                    y74Var.f(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        zl0Var.i(interruptedException);
        throw interruptedException;
    }
}
