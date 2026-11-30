package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
public final class v2a extends a3a {
    public final int n3;
    public final y3a o3;

    public v2a(y3a y3aVar, Context context, int i) {
        super(y3aVar, context);
        this.o3 = y3aVar;
        this.n3 = i;
    }

    @Override
    public final void n0(int i) {
        int i2;
        y3a y3aVar = this.o3;
        p2a p2aVar = y3aVar.g0;
        if (i == 0) {
            y3aVar.y1 = false;
            if (y3aVar.a != -1 && p2aVar.getVisibility() == 0 && p2aVar.getTranslationY() > (-gl.M(51.0f))) {
                if (p2aVar.getTranslationY() > (-gl.M(16.0f))) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                y3aVar.u(i2, 0);
            }
        }
    }

    @Override
    public final void o0(int i) {
        int i2;
        l14 l14Var;
        int min;
        int i3;
        int i4;
        y3a y3aVar = this.o3;
        y3aVar.f();
        boolean z = false;
        if (!y3aVar.y1) {
            int H0 = y3aVar.s0.H0();
            ArrayList arrayList = y3aVar.E0;
            SparseIntArray sparseIntArray = y3aVar.x0;
            if (H0 != -1) {
                int i5 = 40;
                if (arrayList.size() <= 40 || y3aVar.D0) {
                    i5 = arrayList.size() + (y3aVar.O0 ? 1 : 0);
                }
                if (H0 > i5 && H0 > y3aVar.J0.size()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i6);
                        int valueAt = sparseIntArray.valueAt(i6);
                        if (valueAt >= 0) {
                            l14Var = (l14) y3aVar.N0.get(valueAt);
                        } else {
                            l14Var = null;
                        }
                        if (l14Var != null) {
                            boolean z2 = l14Var.h;
                            ArrayList arrayList2 = l14Var.c;
                            if (z2) {
                                min = arrayList2.size();
                            } else {
                                min = Math.min(24, arrayList2.size());
                            }
                            if (H0 > keyAt && H0 <= keyAt + 1 + min) {
                                gz3 gz3Var = y3aVar.e0;
                                if (gz3Var.y != null) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (gz3Var.E != null && gz3Var.b0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                gz3Var.j(i4 + i3 + valueAt, true);
                            }
                        }
                        i6++;
                    }
                } else {
                    y3aVar.e0.j(0, true);
                }
            }
        }
        y3aVar.C();
        q2a q2aVar = y3aVar.f0;
        if (y3aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6) {
            z = true;
        }
        gl.U3(q2aVar, z, 1.0f, true, true);
        y3aVar.l();
    }
}
