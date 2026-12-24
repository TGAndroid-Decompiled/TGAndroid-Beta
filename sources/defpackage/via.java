package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class via extends aja {
    public final int o3;
    public final xja p3;

    public via(xja xjaVar, Context context, int i) {
        super(xjaVar, context);
        this.p3 = xjaVar;
        this.o3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        xja xjaVar = this.p3;
        pia piaVar = xjaVar.j0;
        if (i == 0) {
            xjaVar.B1 = false;
            if (xjaVar.a != -1 && piaVar.getVisibility() == 0 && piaVar.getTranslationY() > (-cn.M(51.0f))) {
                if (piaVar.getTranslationY() > (-cn.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                xjaVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        d84 d84Var;
        int min;
        int i3;
        int i4;
        xja xjaVar = this.p3;
        xjaVar.f();
        boolean z = false;
        if (!xjaVar.B1) {
            int H0 = xjaVar.v0.H0();
            ArrayList arrayList = xjaVar.H0;
            SparseIntArray sparseIntArray = xjaVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || xjaVar.G0) {
                    i5 = arrayList.size() + (xjaVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > xjaVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            d84Var = (d84) xjaVar.Q0.get(valueAt);
                        } else {
                            d84Var = null;
                        }
                        if (d84Var != null) {
                            boolean z2 = d84Var.h;
                            ArrayList arrayList2 = d84Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                a64 a64Var = xjaVar.h0;
                                if (a64Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (a64Var.H != null && a64Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                a64Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    xjaVar.h0.j(0, true);
                }
            }
        }
        xjaVar.B();
        qia qiaVar = xjaVar.i0;
        if (xjaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        cn.X3(qiaVar, z, 1.0f, true, true);
        xjaVar.k();
    }
}
