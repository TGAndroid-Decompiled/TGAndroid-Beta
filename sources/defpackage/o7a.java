package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class o7a extends t7a {
    public final int o3;
    public final r8a p3;

    public o7a(r8a r8aVar, Context context, int i) {
        super(r8aVar, context);
        this.p3 = r8aVar;
        this.o3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        r8a r8aVar = this.p3;
        i7a i7aVar = r8aVar.g0;
        if (i == 0) {
            r8aVar.y1 = false;
            if (r8aVar.a != -1 && i7aVar.getVisibility() == 0 && i7aVar.getTranslationY() > (-ul.M(51.0f))) {
                if (i7aVar.getTranslationY() > (-ul.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                r8aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        k34 k34Var;
        int min;
        int i3;
        int i4;
        r8a r8aVar = this.p3;
        r8aVar.f();
        boolean z = false;
        if (!r8aVar.y1) {
            int H0 = r8aVar.s0.H0();
            ArrayList arrayList = r8aVar.E0;
            SparseIntArray sparseIntArray = r8aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || r8aVar.D0) {
                    i5 = arrayList.size() + (r8aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > r8aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            k34Var = (k34) r8aVar.N0.get(valueAt);
                        } else {
                            k34Var = null;
                        }
                        if (k34Var != null) {
                            boolean z2 = k34Var.h;
                            ArrayList arrayList2 = k34Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                f14 f14Var = r8aVar.e0;
                                if (f14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (f14Var.E != null && f14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                f14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    r8aVar.e0.j(0, true);
                }
            }
        }
        r8aVar.C();
        j7a j7aVar = r8aVar.f0;
        if (r8aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        ul.V3(j7aVar, z, 1.0f, true, true);
        r8aVar.l();
    }
}
