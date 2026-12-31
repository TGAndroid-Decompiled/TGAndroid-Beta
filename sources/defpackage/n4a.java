package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class n4a extends s4a {
    public final int o3;
    public final q5a p3;

    public n4a(q5a q5aVar, Context context, int i) {
        super(q5aVar, context);
        this.p3 = q5aVar;
        this.o3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        q5a q5aVar = this.p3;
        h4a h4aVar = q5aVar.j0;
        if (i == 0) {
            q5aVar.B1 = false;
            if (q5aVar.a != -1 && h4aVar.getVisibility() == 0 && h4aVar.getTranslationY() > (-pm.M(51.0f))) {
                if (h4aVar.getTranslationY() > (-pm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                q5aVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        o24 o24Var;
        int min;
        int i3;
        int i4;
        q5a q5aVar = this.p3;
        q5aVar.f();
        boolean z = false;
        if (!q5aVar.B1) {
            int H0 = q5aVar.v0.H0();
            ArrayList arrayList = q5aVar.H0;
            SparseIntArray sparseIntArray = q5aVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || q5aVar.G0) {
                    i5 = arrayList.size() + (q5aVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > q5aVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            o24Var = (o24) q5aVar.Q0.get(valueAt);
                        } else {
                            o24Var = null;
                        }
                        if (o24Var != null) {
                            boolean z2 = o24Var.h;
                            ArrayList arrayList2 = o24Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                x04 x04Var = q5aVar.h0;
                                if (x04Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (x04Var.H != null && x04Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                x04Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    q5aVar.h0.j(0, true);
                }
            }
        }
        q5aVar.B();
        i4a i4aVar = q5aVar.i0;
        if (q5aVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        pm.Y3(i4aVar, z, 1.0f, true, true);
        q5aVar.k();
    }
}
