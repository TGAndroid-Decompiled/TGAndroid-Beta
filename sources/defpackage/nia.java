package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class nia extends sia {
    public final int o3;
    public final pja p3;

    public nia(pja pjaVar, Context context, int i) {
        super(pjaVar, context);
        this.p3 = pjaVar;
        this.o3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        pja pjaVar = this.p3;
        hia hiaVar = pjaVar.j0;
        if (i == 0) {
            pjaVar.B1 = false;
            if (pjaVar.a != -1 && hiaVar.getVisibility() == 0 && hiaVar.getTranslationY() > (-an.M(51.0f))) {
                if (hiaVar.getTranslationY() > (-an.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                pjaVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        x74 x74Var;
        int min;
        int i3;
        int i4;
        pja pjaVar = this.p3;
        pjaVar.f();
        boolean z = false;
        if (!pjaVar.B1) {
            int H0 = pjaVar.v0.H0();
            ArrayList arrayList = pjaVar.H0;
            SparseIntArray sparseIntArray = pjaVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || pjaVar.G0) {
                    i5 = arrayList.size() + (pjaVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > pjaVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            x74Var = (x74) pjaVar.Q0.get(valueAt);
                        } else {
                            x74Var = null;
                        }
                        if (x74Var != null) {
                            boolean z2 = x74Var.h;
                            ArrayList arrayList2 = x74Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                u54 u54Var = pjaVar.h0;
                                if (u54Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (u54Var.H != null && u54Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                u54Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    pjaVar.h0.j(0, true);
                }
            }
        }
        pjaVar.B();
        iia iiaVar = pjaVar.i0;
        if (pjaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        an.Y3(iiaVar, z, 1.0f, true, true);
        pjaVar.k();
    }
}
