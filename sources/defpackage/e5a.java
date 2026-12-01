package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class e5a extends j5a {
    public final int n3;
    public final h6a o3;

    public e5a(h6a h6aVar, Context context, int i) {
        super(h6aVar, context);
        this.o3 = h6aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        h6a h6aVar = this.o3;
        y4a y4aVar = h6aVar.g0;
        if (i == 0) {
            h6aVar.y1 = false;
            if (h6aVar.a != -1 && y4aVar.getVisibility() == 0 && y4aVar.getTranslationY() > (-gl.M(51.0f))) {
                if (y4aVar.getTranslationY() > (-gl.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                h6aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        l24 l24Var;
        int min;
        int i3;
        int i4;
        h6a h6aVar = this.o3;
        h6aVar.f();
        boolean z = false;
        if (!h6aVar.y1) {
            int H0 = h6aVar.s0.H0();
            ArrayList arrayList = h6aVar.E0;
            SparseIntArray sparseIntArray = h6aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || h6aVar.D0) {
                    i5 = arrayList.size() + (h6aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > h6aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            l24Var = (l24) h6aVar.N0.get(valueAt);
                        } else {
                            l24Var = null;
                        }
                        if (l24Var != null) {
                            boolean z2 = l24Var.h;
                            ArrayList arrayList2 = l24Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                g04 g04Var = h6aVar.e0;
                                if (g04Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (g04Var.E != null && g04Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                g04Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    h6aVar.e0.j(0, true);
                }
            }
        }
        h6aVar.C();
        z4a z4aVar = h6aVar.f0;
        if (h6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        gl.U3(z4aVar, z, 1.0f, true, true);
        h6aVar.l();
    }
}
