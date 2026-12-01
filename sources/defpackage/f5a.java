package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class f5a extends k5a {
    public final int n3;
    public final i6a o3;

    public f5a(i6a i6aVar, Context context, int i) {
        super(i6aVar, context);
        this.o3 = i6aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        i6a i6aVar = this.o3;
        z4a z4aVar = i6aVar.g0;
        if (i == 0) {
            i6aVar.y1 = false;
            if (i6aVar.a != -1 && z4aVar.getVisibility() == 0 && z4aVar.getTranslationY() > (-gl.M(51.0f))) {
                if (z4aVar.getTranslationY() > (-gl.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                i6aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        k24 k24Var;
        int min;
        int i3;
        int i4;
        i6a i6aVar = this.o3;
        i6aVar.f();
        boolean z = false;
        if (!i6aVar.y1) {
            int H0 = i6aVar.s0.H0();
            ArrayList arrayList = i6aVar.E0;
            SparseIntArray sparseIntArray = i6aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || i6aVar.D0) {
                    i5 = arrayList.size() + (i6aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > i6aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            k24Var = (k24) i6aVar.N0.get(valueAt);
                        } else {
                            k24Var = null;
                        }
                        if (k24Var != null) {
                            boolean z2 = k24Var.h;
                            ArrayList arrayList2 = k24Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                f04 f04Var = i6aVar.e0;
                                if (f04Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (f04Var.E != null && f04Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                f04Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    i6aVar.e0.j(0, true);
                }
            }
        }
        i6aVar.C();
        a5a a5aVar = i6aVar.f0;
        if (i6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        gl.U3(a5aVar, z, 1.0f, true, true);
        i6aVar.l();
    }
}
