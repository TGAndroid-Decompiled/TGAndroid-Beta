package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class f9a extends k9a {
    public final int o3;
    public final jaa p3;

    public f9a(jaa jaaVar, Context context, int i) {
        super(jaaVar, context);
        this.p3 = jaaVar;
        this.o3 = i;
    }

    @Override
    public final void o0(int i) {
        int i2;
        jaa jaaVar = this.p3;
        z8a z8aVar = jaaVar.g0;
        if (i == 0) {
            jaaVar.y1 = false;
            if (jaaVar.a != -1 && z8aVar.getVisibility() == 0 && z8aVar.getTranslationY() > (-bm.M(51.0f))) {
                if (z8aVar.getTranslationY() > (-bm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                jaaVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void p0(int i) {
        int i2;
        a44 a44Var;
        int min;
        int i3;
        int i4;
        jaa jaaVar = this.p3;
        jaaVar.f();
        boolean z = false;
        if (!jaaVar.y1) {
            int H0 = jaaVar.s0.H0();
            ArrayList arrayList = jaaVar.E0;
            SparseIntArray sparseIntArray = jaaVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || jaaVar.D0) {
                    i5 = arrayList.size() + (jaaVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > jaaVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            a44Var = (a44) jaaVar.N0.get(valueAt);
                        } else {
                            a44Var = null;
                        }
                        if (a44Var != null) {
                            boolean z2 = a44Var.h;
                            ArrayList arrayList2 = a44Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                v14 v14Var = jaaVar.e0;
                                if (v14Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (v14Var.E != null && v14Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                v14Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    jaaVar.e0.j(0, true);
                }
            }
        }
        jaaVar.C();
        a9a a9aVar = jaaVar.f0;
        if (jaaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        bm.W3(a9aVar, z, 1.0f, true, true);
        jaaVar.l();
    }
}
