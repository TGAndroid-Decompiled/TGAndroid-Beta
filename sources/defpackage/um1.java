package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class um1 extends rga {
    public final y31 g;
    public final AtomicReferenceArray h;

    public um1(long j, um1 um1Var, y31 y31Var, int i) {
        super(j, um1Var, i);
        this.g = y31Var;
        this.h = new AtomicReferenceArray(a41.b << 1);
    }

    @Override
    public final int g() {
        return a41.b;
    }

    @Override
    public final void h(int r5, defpackage.i23 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um1.h(int, i23):void");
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
            y31 y31Var = this.g;
            y31Var.getClass();
            y31Var.F((this.d * a41.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, a36 a36Var) {
        this.h.set((i << 1) + 1, a36Var);
    }
}
