package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class u5a extends z5a {
    public final int n3;
    public final x6a o3;

    public u5a(x6a x6aVar, Context context, int i) {
        super(x6aVar, context);
        this.o3 = x6aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        x6a x6aVar = this.o3;
        o5a o5aVar = x6aVar.g0;
        if (i == 0) {
            x6aVar.y1 = false;
            if (x6aVar.a != -1 && o5aVar.getVisibility() == 0 && o5aVar.getTranslationY() > (-ol.M(51.0f))) {
                if (o5aVar.getTranslationY() > (-ol.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                x6aVar.u(i2, 0);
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
        x6a x6aVar = this.o3;
        x6aVar.f();
        boolean z = false;
        if (!x6aVar.y1) {
            int H0 = x6aVar.s0.H0();
            ArrayList arrayList = x6aVar.E0;
            SparseIntArray sparseIntArray = x6aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || x6aVar.D0) {
                    i5 = arrayList.size() + (x6aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > x6aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            f34Var = (f34) x6aVar.N0.get(valueAt);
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
                                a14 a14Var = x6aVar.e0;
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
                    x6aVar.e0.j(0, true);
                }
            }
        }
        x6aVar.C();
        p5a p5aVar = x6aVar.f0;
        if (x6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        ol.U3(p5aVar, z, 1.0f, true, true);
        x6aVar.l();
    }
}
