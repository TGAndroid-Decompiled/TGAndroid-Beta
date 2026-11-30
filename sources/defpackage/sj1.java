package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class sj1 extends z2a {
    public final a11 g;
    public final AtomicReferenceArray h;

    public sj1(long j, sj1 sj1Var, a11 a11Var, int i) {
        super(j, sj1Var, i);
        this.g = a11Var;
        this.h = new AtomicReferenceArray(c11.b << 1);
    }

    @Override
    public final int g() {
        return c11.b;
    }

    @Override
    public final void h(int r5, defpackage.xx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sj1.h(int, xx2):void");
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
            a11 a11Var = this.g;
            a11Var.getClass();
            a11Var.F((this.d * c11.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, sy5 sy5Var) {
        this.h.set((i << 1) + 1, sy5Var);
    }
}
