package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class ek1 extends b4a {
    public final l11 g;
    public final AtomicReferenceArray h;

    public ek1(long j, ek1 ek1Var, l11 l11Var, int i) {
        super(j, ek1Var, i);
        this.g = l11Var;
        this.h = new AtomicReferenceArray(n11.b << 1);
    }

    @Override
    public final int g() {
        return n11.b;
    }

    @Override
    public final void h(int r5, defpackage.qy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek1.h(int, qy2):void");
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
            l11 l11Var = this.g;
            l11Var.getClass();
            l11Var.F((this.d * n11.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, yd3 yd3Var) {
        this.h.set((i << 1) + 1, yd3Var);
    }
}
