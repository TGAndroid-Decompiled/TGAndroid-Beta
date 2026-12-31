package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class nk1 extends j3a {
    public final h21 g;
    public final AtomicReferenceArray h;

    public nk1(long j, nk1 nk1Var, h21 h21Var, int i) {
        super(j, nk1Var, i);
        this.g = h21Var;
        this.h = new AtomicReferenceArray(j21.b << 1);
    }

    @Override
    public final int g() {
        return j21.b;
    }

    @Override
    public final void h(int r5, defpackage.ux2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk1.h(int, ux2):void");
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
            h21 h21Var = this.g;
            h21Var.getClass();
            h21Var.F((this.d * j21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, xt2 xt2Var) {
        this.h.set((i << 1) + 1, xt2Var);
    }
}
