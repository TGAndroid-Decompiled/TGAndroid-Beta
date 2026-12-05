package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class d7a extends i7a {
    public final int n3;
    public final g8a o3;

    public d7a(g8a g8aVar, Context context, int i) {
        super(g8aVar, context);
        this.o3 = g8aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        g8a g8aVar = this.o3;
        x6a x6aVar = g8aVar.g0;
        if (i == 0) {
            g8aVar.y1 = false;
            if (g8aVar.a != -1 && x6aVar.getVisibility() == 0 && x6aVar.getTranslationY() > (-pl.M(51.0f))) {
                if (x6aVar.getTranslationY() > (-pl.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                g8aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        g34 g34Var;
        int min;
        int i3;
        int i4;
        g8a g8aVar = this.o3;
        g8aVar.f();
        boolean z = false;
        if (!g8aVar.y1) {
            int H0 = g8aVar.s0.H0();
            ArrayList arrayList = g8aVar.E0;
            SparseIntArray sparseIntArray = g8aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || g8aVar.D0) {
                    i5 = arrayList.size() + (g8aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > g8aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            g34Var = (g34) g8aVar.N0.get(valueAt);
                        } else {
                            g34Var = null;
                        }
                        if (g34Var != null) {
                            boolean z2 = g34Var.h;
                            ArrayList arrayList2 = g34Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                b14 b14Var = g8aVar.e0;
                                if (b14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (b14Var.E != null && b14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                b14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    g8aVar.e0.j(0, true);
                }
            }
        }
        g8aVar.C();
        y6a y6aVar = g8aVar.f0;
        if (g8aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        pl.V3(y6aVar, z, 1.0f, true, true);
        g8aVar.l();
    }
}
