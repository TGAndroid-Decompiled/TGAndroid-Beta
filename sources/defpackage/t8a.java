package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class t8a extends y8a {
    public final int o3;
    public final v9a p3;

    public t8a(v9a v9aVar, Context context, int i) {
        super(v9aVar, context);
        this.p3 = v9aVar;
        this.o3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        v9a v9aVar = this.p3;
        n8a n8aVar = v9aVar.j0;
        if (i == 0) {
            v9aVar.B1 = false;
            if (v9aVar.a != -1 && n8aVar.getVisibility() == 0 && n8aVar.getTranslationY() > (-nm.M(51.0f))) {
                if (n8aVar.getTranslationY() > (-nm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                v9aVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        i44 i44Var;
        int min;
        int i3;
        int i4;
        v9a v9aVar = this.p3;
        v9aVar.f();
        boolean z = false;
        if (!v9aVar.B1) {
            int H0 = v9aVar.v0.H0();
            ArrayList arrayList = v9aVar.H0;
            SparseIntArray sparseIntArray = v9aVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || v9aVar.G0) {
                    i5 = arrayList.size() + (v9aVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > v9aVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            i44Var = (i44) v9aVar.Q0.get(valueAt);
                        } else {
                            i44Var = null;
                        }
                        if (i44Var != null) {
                            boolean z2 = i44Var.h;
                            ArrayList arrayList2 = i44Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                q24 q24Var = v9aVar.h0;
                                if (q24Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (q24Var.H != null && q24Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                q24Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    v9aVar.h0.j(0, true);
                }
            }
        }
        v9aVar.B();
        o8a o8aVar = v9aVar.i0;
        if (v9aVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        nm.Y3(o8aVar, z, 1.0f, true, true);
        v9aVar.k();
    }
}
