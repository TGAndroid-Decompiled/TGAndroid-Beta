package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class qk1 extends a2a {
    public final z11 g;
    public final AtomicReferenceArray h;

    public qk1(long j, qk1 qk1Var, z11 z11Var, int i) {
        super(j, qk1Var, i);
        this.g = z11Var;
        this.h = new AtomicReferenceArray(b21.b << 1);
    }

    @Override
    public final int g() {
        return b21.b;
    }

    @Override
    public final void h(int r5, defpackage.sy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk1.h(int, sy2):void");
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
            z11 z11Var = this.g;
            z11Var.getClass();
            z11Var.F((this.d * b21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, ky5 ky5Var) {
        this.h.set((i << 1) + 1, ky5Var);
    }
}
