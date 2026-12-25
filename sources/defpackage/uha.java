package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class uha extends zha {
    public final int o3;
    public final xia p3;

    public uha(xia xiaVar, Context context, int i) {
        super(xiaVar, context);
        this.p3 = xiaVar;
        this.o3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        xia xiaVar = this.p3;
        oha ohaVar = xiaVar.j0;
        if (i == 0) {
            xiaVar.B1 = false;
            if (xiaVar.a != -1 && ohaVar.getVisibility() == 0 && ohaVar.getTranslationY() > (-cn.M(51.0f))) {
                if (ohaVar.getTranslationY() > (-cn.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                xiaVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        b84 b84Var;
        int min;
        int i3;
        int i4;
        xia xiaVar = this.p3;
        xiaVar.f();
        boolean z = false;
        if (!xiaVar.B1) {
            int H0 = xiaVar.v0.H0();
            ArrayList arrayList = xiaVar.H0;
            SparseIntArray sparseIntArray = xiaVar.A0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || xiaVar.G0) {
                    i5 = arrayList.size() + (xiaVar.R0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > xiaVar.M0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            b84Var = (b84) xiaVar.Q0.get(valueAt);
                        } else {
                            b84Var = null;
                        }
                        if (b84Var != null) {
                            boolean z2 = b84Var.h;
                            ArrayList arrayList2 = b84Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                y54 y54Var = xiaVar.h0;
                                if (y54Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (y54Var.H != null && y54Var.e0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                y54Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    xiaVar.h0.j(0, true);
                }
            }
        }
        xiaVar.B();
        pha phaVar = xiaVar.i0;
        if (xiaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        cn.X3(phaVar, z, 1.0f, true, true);
        xiaVar.k();
    }
}
