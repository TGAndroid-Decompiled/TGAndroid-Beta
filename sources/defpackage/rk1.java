package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class rk1 extends s4a {
    public final x11 g;
    public final AtomicReferenceArray h;

    public rk1(long j, rk1 rk1Var, x11 x11Var, int i) {
        super(j, rk1Var, i);
        this.g = x11Var;
        this.h = new AtomicReferenceArray(z11.b << 1);
    }

    @Override
    public final int g() {
        return z11.b;
    }

    @Override
    public final void h(int r5, defpackage.jz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk1.h(int, jz2):void");
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.h.get((i << 1) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            x11 x11Var = this.g;
            x11Var.getClass();
            x11Var.F((this.d * z11.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, iu5 iu5Var) {
        this.h.set((i << 1) + 1, iu5Var);
    }
}
