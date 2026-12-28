package defpackage;

import sun.misc.Unsafe;
public final class qi2 extends l26 {
    public final lc1 e;

    public qi2(lc1 lc1Var) {
        this.e = lc1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        v26 j = j();
        lc1 lc1Var = this.e;
        Throwable p = lc1Var.p(j);
        if (lc1Var.w()) {
            ns3 ns3Var = (ns3) lc1Var.d;
            long j2 = ns3.n;
            loop0: while (true) {
                Object objectVolatile = ny.a.getObjectVolatile(ns3Var, j2);
                lv2 lv2Var = l1g.b;
                if (uy5.a(objectVolatile, lv2Var)) {
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(ns3Var, ns3.n, lv2Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ns3Var, j2) == lv2Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = ny.a;
                        if (unsafe2.compareAndSwapObject(ns3Var, ns3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ns3Var, j2) == objectVolatile);
                }
            }
        }
        lc1Var.m(p);
        if (!lc1Var.w()) {
            lc1Var.n();
        }
    }
}
