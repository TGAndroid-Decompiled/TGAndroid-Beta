package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class gba extends lba {
    public final int l3;
    public final jca m3;

    public gba(jca jcaVar, Context context, int i) {
        super(jcaVar, context);
        this.m3 = jcaVar;
        this.l3 = i;
    }

    @Override
    public final void p0(int i) {
        int i2;
        jca jcaVar = this.m3;
        aba abaVar = jcaVar.g0;
        if (i == 0) {
            jcaVar.y1 = false;
            if (jcaVar.a != -1 && abaVar.getVisibility() == 0 && abaVar.getTranslationY() > (-bm.M(51.0f))) {
                if (abaVar.getTranslationY() > (-bm.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                jcaVar.t(i2, 0);
            }
        }
    }

    @Override
    public final void q0(int i) {
        int i2;
        b44 b44Var;
        int min;
        int i3;
        int i4;
        jca jcaVar = this.m3;
        jcaVar.f();
        boolean z = false;
        if (!jcaVar.y1) {
            int H0 = jcaVar.s0.H0();
            ArrayList arrayList = jcaVar.E0;
            SparseIntArray sparseIntArray = jcaVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || jcaVar.D0) {
                    i5 = arrayList.size() + (jcaVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > jcaVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            b44Var = (b44) jcaVar.N0.get(valueAt);
                        } else {
                            b44Var = null;
                        }
                        if (b44Var != null) {
                            boolean z2 = b44Var.h;
                            ArrayList arrayList2 = b44Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                x14 x14Var = jcaVar.e0;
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
                    jcaVar.e0.j(0, true);
                }
            }
        }
        jcaVar.B();
        bba bbaVar = jcaVar.f0;
        if (jcaVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.l3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        bm.X3(bbaVar, z, 1.0f, true, true);
        jcaVar.k();
    }
}
