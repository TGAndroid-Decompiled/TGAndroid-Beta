package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class l9a extends q9a {
    public final int o3;
    public final paa p3;

    public l9a(paa paaVar, Context context, int i) {
        super(paaVar, context);
        this.p3 = paaVar;
        this.o3 = i;
    }

    @Override
    public final void o0(int i) {
        int i2;
        paa paaVar = this.p3;
        f9a f9aVar = paaVar.g0;
        if (i == 0) {
            paaVar.y1 = false;
            if (paaVar.a != -1 && f9aVar.getVisibility() == 0 && f9aVar.getTranslationY() > (-bm.M(51.0f))) {
                if (f9aVar.getTranslationY() > (-bm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                paaVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void p0(int i) {
        int i2;
        d44 d44Var;
        int min;
        int i3;
        int i4;
        paa paaVar = this.p3;
        paaVar.f();
        boolean z = false;
        if (!paaVar.y1) {
            int H0 = paaVar.s0.H0();
            ArrayList arrayList = paaVar.E0;
            SparseIntArray sparseIntArray = paaVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || paaVar.D0) {
                    i5 = arrayList.size() + (paaVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > paaVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            d44Var = (d44) paaVar.N0.get(valueAt);
                        } else {
                            d44Var = null;
                        }
                        if (d44Var != null) {
                            boolean z2 = d44Var.h;
                            ArrayList arrayList2 = d44Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                y14 y14Var = paaVar.e0;
                                if (y14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (y14Var.E != null && y14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                y14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    paaVar.e0.j(0, true);
                }
            }
        }
        paaVar.C();
        g9a g9aVar = paaVar.f0;
        if (paaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        bm.W3(g9aVar, z, 1.0f, true, true);
        paaVar.l();
    }
}
