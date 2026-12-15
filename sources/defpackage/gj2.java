package defpackage;

import sun.misc.Unsafe;
public final class gj2 extends t16 {
    public final jc1 e;

    public gj2(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        d26 j = j();
        jc1 jc1Var = this.e;
        Throwable p = jc1Var.p(j);
        if (jc1Var.w()) {
            vr3 vr3Var = (vr3) jc1Var.d;
            long j2 = vr3.n;
            loop0: while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(vr3Var, j2);
                vk9 vk9Var = ohc.b;
                if (by5.a(objectVolatile, vk9Var)) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(vr3Var, vr3.n, vk9Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(vr3Var, j2) == vk9Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(vr3Var, vr3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(vr3Var, j2) == objectVolatile);
                }
            }
        }
        jc1Var.m(p);
        if (!jc1Var.w()) {
            jc1Var.n();
        }
    }
}
