package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class qm1 extends jha {
    public final u31 g;
    public final AtomicReferenceArray h;

    public qm1(long j, qm1 qm1Var, u31 u31Var, int i) {
        super(j, qm1Var, i);
        this.g = u31Var;
        this.h = new AtomicReferenceArray(w31.b << 1);
    }

    @Override
    public final int g() {
        return w31.b;
    }

    @Override
    public final void h(int r5, defpackage.c23 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm1.h(int, c23):void");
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
            u31 u31Var = this.g;
            u31Var.getClass();
            u31Var.F((this.d * w31.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, dy2 dy2Var) {
        this.h.set((i << 1) + 1, dy2Var);
    }
}
