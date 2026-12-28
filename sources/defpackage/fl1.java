package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class fl1 extends p7a {
    public final s21 g;
    public final AtomicReferenceArray h;

    public fl1(long j, fl1 fl1Var, s21 s21Var, int i) {
        super(j, fl1Var, i);
        this.g = s21Var;
        this.h = new AtomicReferenceArray(u21.b << 1);
    }

    @Override
    public final int g() {
        return u21.b;
    }

    @Override
    public final void h(int r5, defpackage.hz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl1.h(int, hz2):void");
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
            s21 s21Var = this.g;
            s21Var.getClass();
            s21Var.F((this.d * u21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, lv2 lv2Var) {
        this.h.set((i << 1) + 1, lv2Var);
    }
}
