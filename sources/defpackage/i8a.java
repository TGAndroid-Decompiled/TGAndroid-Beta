package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class i8a extends n8a {
    public final int o3;
    public final m9a p3;

    public i8a(m9a m9aVar, Context context, int i) {
        super(m9aVar, context);
        this.p3 = m9aVar;
        this.o3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        m9a m9aVar = this.p3;
        c8a c8aVar = m9aVar.g0;
        if (i == 0) {
            m9aVar.y1 = false;
            if (m9aVar.a != -1 && c8aVar.getVisibility() == 0 && c8aVar.getTranslationY() > (-bm.M(51.0f))) {
                if (c8aVar.getTranslationY() > (-bm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                m9aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        o34 o34Var;
        int min;
        int i3;
        int i4;
        m9a m9aVar = this.p3;
        m9aVar.f();
        boolean z = false;
        if (!m9aVar.y1) {
            int H0 = m9aVar.s0.H0();
            ArrayList arrayList = m9aVar.E0;
            SparseIntArray sparseIntArray = m9aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || m9aVar.D0) {
                    i5 = arrayList.size() + (m9aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > m9aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            o34Var = (o34) m9aVar.N0.get(valueAt);
                        } else {
                            o34Var = null;
                        }
                        if (o34Var != null) {
                            boolean z2 = o34Var.h;
                            ArrayList arrayList2 = o34Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                k14 k14Var = m9aVar.e0;
                                if (k14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (k14Var.E != null && k14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                k14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    m9aVar.e0.j(0, true);
                }
            }
        }
        m9aVar.C();
        d8a d8aVar = m9aVar.f0;
        if (m9aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        bm.W3(d8aVar, z, 1.0f, true, true);
        m9aVar.l();
    }
}
