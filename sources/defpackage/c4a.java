package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class c4a extends h4a {
    public final int n3;
    public final f5a o3;

    public c4a(f5a f5aVar, Context context, int i) {
        super(f5aVar, context);
        this.o3 = f5aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        f5a f5aVar = this.o3;
        w3a w3aVar = f5aVar.g0;
        if (i == 0) {
            f5aVar.y1 = false;
            if (f5aVar.a != -1 && w3aVar.getVisibility() == 0 && w3aVar.getTranslationY() > (-hl.M(51.0f))) {
                if (w3aVar.getTranslationY() > (-hl.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                f5aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        o14 o14Var;
        int min;
        int i3;
        int i4;
        f5a f5aVar = this.o3;
        f5aVar.f();
        boolean z = false;
        if (!f5aVar.y1) {
            int H0 = f5aVar.s0.H0();
            ArrayList arrayList = f5aVar.E0;
            SparseIntArray sparseIntArray = f5aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || f5aVar.D0) {
                    i5 = arrayList.size() + (f5aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > f5aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            o14Var = (o14) f5aVar.N0.get(valueAt);
                        } else {
                            o14Var = null;
                        }
                        if (o14Var != null) {
                            boolean z2 = o14Var.h;
                            ArrayList arrayList2 = o14Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                jz3 jz3Var = f5aVar.e0;
                                if (jz3Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (jz3Var.E != null && jz3Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                jz3Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    f5aVar.e0.j(0, true);
                }
            }
        }
        f5aVar.C();
        x3a x3aVar = f5aVar.f0;
        if (f5aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        hl.U3(x3aVar, z, 1.0f, true, true);
        f5aVar.l();
    }
}
