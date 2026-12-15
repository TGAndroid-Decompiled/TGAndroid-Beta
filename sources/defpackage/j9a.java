package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class j9a extends o9a {
    public final int o3;
    public final naa p3;

    public j9a(naa naaVar, Context context, int i) {
        super(naaVar, context);
        this.p3 = naaVar;
        this.o3 = i;
    }

    @Override
    public final void o0(int i) {
        int i2;
        naa naaVar = this.p3;
        d9a d9aVar = naaVar.g0;
        if (i == 0) {
            naaVar.y1 = false;
            if (naaVar.a != -1 && d9aVar.getVisibility() == 0 && d9aVar.getTranslationY() > (-bm.M(51.0f))) {
                if (d9aVar.getTranslationY() > (-bm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                naaVar.u(i2, 0);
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
        naa naaVar = this.p3;
        naaVar.f();
        boolean z = false;
        if (!naaVar.y1) {
            int H0 = naaVar.s0.H0();
            ArrayList arrayList = naaVar.E0;
            SparseIntArray sparseIntArray = naaVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || naaVar.D0) {
                    i5 = arrayList.size() + (naaVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > naaVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            d44Var = (d44) naaVar.N0.get(valueAt);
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
                                y14 y14Var = naaVar.e0;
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
                    naaVar.e0.j(0, true);
                }
            }
        }
        naaVar.C();
        e9a e9aVar = naaVar.f0;
        if (naaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        bm.W3(e9aVar, z, 1.0f, true, true);
        naaVar.l();
    }
}
