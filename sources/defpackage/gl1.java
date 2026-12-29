package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class gl1 extends k9a {
    public final t21 g;
    public final AtomicReferenceArray h;

    public gl1(long j, gl1 gl1Var, t21 t21Var, int i) {
        super(j, gl1Var, i);
        this.g = t21Var;
        this.h = new AtomicReferenceArray(v21.b << 1);
    }

    @Override
    public final int g() {
        return v21.b;
    }

    @Override
    public final void h(int r5, defpackage.jz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl1.h(int, jz2):void");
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
            t21 t21Var = this.g;
            t21Var.getClass();
            t21Var.F((this.d * v21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, mv2 mv2Var) {
        this.h.set((i << 1) + 1, mv2Var);
    }
}
