package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class oaa extends taa {
    public final int o3;
    public final qba p3;

    public oaa(qba qbaVar, Context context, int i) {
        super(qbaVar, context);
        this.p3 = qbaVar;
        this.o3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        qba qbaVar = this.p3;
        iaa iaaVar = qbaVar.j0;
        if (i == 0) {
            qbaVar.B1 = false;
            if (qbaVar.a != -1 && iaaVar.getVisibility() == 0 && iaaVar.getTranslationY() > (-nm.M(51.0f))) {
                if (iaaVar.getTranslationY() > (-nm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                qbaVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        j44 j44Var;
        int min;
        int i3;
        int i4;
        qba qbaVar = this.p3;
        qbaVar.f();
        boolean z = false;
        if (!qbaVar.B1) {
            int H0 = qbaVar.v0.H0();
            ArrayList arrayList = qbaVar.H0;
            SparseIntArray sparseIntArray = qbaVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || qbaVar.G0) {
                    i5 = arrayList.size() + (qbaVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > qbaVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            j44Var = (j44) qbaVar.Q0.get(valueAt);
                        } else {
                            j44Var = null;
                        }
                        if (j44Var != null) {
                            boolean z2 = j44Var.h;
                            ArrayList arrayList2 = j44Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                r24 r24Var = qbaVar.h0;
                                if (r24Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (r24Var.H != null && r24Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                r24Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    qbaVar.h0.j(0, true);
                }
            }
        }
        qbaVar.B();
        jaa jaaVar = qbaVar.i0;
        if (qbaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        nm.Y3(jaaVar, z, 1.0f, true, true);
        qbaVar.k();
    }
}
