package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class v5a extends a6a {
    public final int n3;
    public final y6a o3;

    public v5a(y6a y6aVar, Context context, int i) {
        super(y6aVar, context);
        this.o3 = y6aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        y6a y6aVar = this.o3;
        p5a p5aVar = y6aVar.g0;
        if (i == 0) {
            y6aVar.y1 = false;
            if (y6aVar.a != -1 && p5aVar.getVisibility() == 0 && p5aVar.getTranslationY() > (-ol.M(51.0f))) {
                if (p5aVar.getTranslationY() > (-ol.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                y6aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        f34 f34Var;
        int min;
        int i3;
        int i4;
        y6a y6aVar = this.o3;
        y6aVar.f();
        boolean z = false;
        if (!y6aVar.y1) {
            int H0 = y6aVar.s0.H0();
            ArrayList arrayList = y6aVar.E0;
            SparseIntArray sparseIntArray = y6aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || y6aVar.D0) {
                    i5 = arrayList.size() + (y6aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > y6aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            f34Var = (f34) y6aVar.N0.get(valueAt);
                        } else {
                            f34Var = null;
                        }
                        if (f34Var != null) {
                            boolean z2 = f34Var.h;
                            ArrayList arrayList2 = f34Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                a14 a14Var = y6aVar.e0;
                                if (a14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (a14Var.E != null && a14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                a14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    y6aVar.e0.j(0, true);
                }
            }
        }
        y6aVar.C();
        q5a q5aVar = y6aVar.f0;
        if (y6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        ol.U3(q5aVar, z, 1.0f, true, true);
        y6aVar.l();
    }
}
