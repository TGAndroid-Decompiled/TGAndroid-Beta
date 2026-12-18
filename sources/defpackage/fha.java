package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class fha extends kha {
    public final int p3;
    public final iia q3;

    public fha(iia iiaVar, Context context, int i) {
        super(iiaVar, context);
        this.q3 = iiaVar;
        this.p3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        iia iiaVar = this.q3;
        zga zgaVar = iiaVar.j0;
        if (i == 0) {
            iiaVar.B1 = false;
            if (iiaVar.a != -1 && zgaVar.getVisibility() == 0 && zgaVar.getTranslationY() > (-cm.M(51.0f))) {
                if (zgaVar.getTranslationY() > (-cm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                iiaVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        w64 w64Var;
        int min;
        int i3;
        int i4;
        iia iiaVar = this.q3;
        iiaVar.f();
        boolean z = false;
        if (!iiaVar.B1) {
            int H0 = iiaVar.v0.H0();
            ArrayList arrayList = iiaVar.H0;
            SparseIntArray sparseIntArray = iiaVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || iiaVar.G0) {
                    i5 = arrayList.size() + (iiaVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > iiaVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            w64Var = (w64) iiaVar.Q0.get(valueAt);
                        } else {
                            w64Var = null;
                        }
                        if (w64Var != null) {
                            boolean z2 = w64Var.h;
                            ArrayList arrayList2 = w64Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                t44 t44Var = iiaVar.h0;
                                if (t44Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (t44Var.H != null && t44Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                t44Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    iiaVar.h0.j(0, true);
                }
            }
        }
        iiaVar.B();
        aha ahaVar = iiaVar.i0;
        if (iiaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.p3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        cm.W3(ahaVar, z, 1.0f, true, true);
        iiaVar.k();
    }
}
