package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class i9a extends n9a {
    public final int o3;
    public final maa p3;

    public i9a(maa maaVar, Context context, int i) {
        super(maaVar, context);
        this.p3 = maaVar;
        this.o3 = i;
    }

    @Override
    public final void o0(int i) {
        int i2;
        maa maaVar = this.p3;
        c9a c9aVar = maaVar.g0;
        if (i == 0) {
            maaVar.y1 = false;
            if (maaVar.a != -1 && c9aVar.getVisibility() == 0 && c9aVar.getTranslationY() > (-bm.M(51.0f))) {
                if (c9aVar.getTranslationY() > (-bm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                maaVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void p0(int i) {
        int i2;
        c44 c44Var;
        int min;
        int i3;
        int i4;
        maa maaVar = this.p3;
        maaVar.f();
        boolean z = false;
        if (!maaVar.y1) {
            int H0 = maaVar.s0.H0();
            ArrayList arrayList = maaVar.E0;
            SparseIntArray sparseIntArray = maaVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || maaVar.D0) {
                    i5 = arrayList.size() + (maaVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > maaVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            c44Var = (c44) maaVar.N0.get(valueAt);
                        } else {
                            c44Var = null;
                        }
                        if (c44Var != null) {
                            boolean z2 = c44Var.h;
                            ArrayList arrayList2 = c44Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                x14 x14Var = maaVar.e0;
                                if (x14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (x14Var.E != null && x14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                x14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    maaVar.e0.j(0, true);
                }
            }
        }
        maaVar.C();
        d9a d9aVar = maaVar.f0;
        if (maaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        bm.W3(d9aVar, z, 1.0f, true, true);
        maaVar.l();
    }
}
