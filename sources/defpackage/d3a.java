package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class d3a extends i3a {
    public final int n3;
    public final g4a o3;

    public d3a(g4a g4aVar, Context context, int i) {
        super(g4aVar, context);
        this.o3 = g4aVar;
        this.n3 = i;
    }

    @Override
    public final void m0(int i) {
        int i2;
        g4a g4aVar = this.o3;
        x2a x2aVar = g4aVar.g0;
        if (i == 0) {
            g4aVar.y1 = false;
            if (g4aVar.a != -1 && x2aVar.getVisibility() == 0 && x2aVar.getTranslationY() > (-hm.L(51.0f))) {
                if (x2aVar.getTranslationY() > (-hm.L(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                g4aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void n0(int i) {
        int i2;
        h24 h24Var;
        int min;
        int i3;
        int i4;
        g4a g4aVar = this.o3;
        g4aVar.f();
        boolean z = false;
        if (!g4aVar.y1) {
            int H0 = g4aVar.s0.H0();
            ArrayList arrayList = g4aVar.E0;
            SparseIntArray sparseIntArray = g4aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || g4aVar.D0) {
                    i5 = arrayList.size() + (g4aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > g4aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            h24Var = (h24) g4aVar.N0.get(valueAt);
                        } else {
                            h24Var = null;
                        }
                        if (h24Var != null) {
                            boolean z2 = h24Var.h;
                            ArrayList arrayList2 = h24Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                c04 c04Var = g4aVar.e0;
                                if (c04Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (c04Var.E != null && c04Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                c04Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    g4aVar.e0.j(0, true);
                }
            }
        }
        g4aVar.C();
        y2a y2aVar = g4aVar.f0;
        if (g4aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        hm.T3(y2aVar, z, 1.0f, true, true);
        g4aVar.l();
    }
}
