package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class b8a extends g8a {
    public final int o3;
    public final e9a p3;

    public b8a(e9a e9aVar, Context context, int i) {
        super(e9aVar, context);
        this.p3 = e9aVar;
        this.o3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        e9a e9aVar = this.p3;
        v7a v7aVar = e9aVar.g0;
        if (i == 0) {
            e9aVar.y1 = false;
            if (e9aVar.a != -1 && v7aVar.getVisibility() == 0 && v7aVar.getTranslationY() > (-am.M(51.0f))) {
                if (v7aVar.getTranslationY() > (-am.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                e9aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        m34 m34Var;
        int min;
        int i3;
        int i4;
        e9a e9aVar = this.p3;
        e9aVar.f();
        boolean z = false;
        if (!e9aVar.y1) {
            int H0 = e9aVar.s0.H0();
            ArrayList arrayList = e9aVar.E0;
            SparseIntArray sparseIntArray = e9aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || e9aVar.D0) {
                    i5 = arrayList.size() + (e9aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > e9aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            m34Var = (m34) e9aVar.N0.get(valueAt);
                        } else {
                            m34Var = null;
                        }
                        if (m34Var != null) {
                            boolean z2 = m34Var.h;
                            ArrayList arrayList2 = m34Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                i14 i14Var = e9aVar.e0;
                                if (i14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (i14Var.E != null && i14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                i14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    e9aVar.e0.j(0, true);
                }
            }
        }
        e9aVar.C();
        w7a w7aVar = e9aVar.f0;
        if (e9aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        am.W3(w7aVar, z, 1.0f, true, true);
        e9aVar.l();
    }
}
