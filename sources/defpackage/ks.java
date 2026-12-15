package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ks extends og9 {
    public final byte a;
    public final Object b;

    public ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        int i5 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                os osVar = (os) obj;
                int b2 = recyclerView.V(view).b();
                if (b2 == 0) {
                    rect.left = bm.M(18.0f);
                }
                if (b2 == osVar.getAdapter().b() - 1) {
                    rect.right = bm.M(18.0f);
                    return;
                }
                int b3 = osVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((osVar.getWidth() - bm.M(36.0f)) - (bm.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = bm.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.T(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    return;
                }
                return;
            case 2:
                zp3 zp3Var = (zp3) obj;
                if (zp3Var.G0 > 0.0f && RecyclerView.T(view) == 0) {
                    rect.bottom += (int) zp3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((jz3) obj).e.C1(RecyclerView.T(view))) {
                    i5 = bm.M(4.0f);
                }
                rect.right = i5;
                rect.bottom = bm.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof k14;
                ex exVar = ((l14) obj).m1;
                if (z5) {
                    rect.left = -exVar.getPaddingLeft();
                    rect.right = -exVar.getPaddingRight();
                    return;
                }
                exVar.getClass();
                if (RecyclerView.T(view) == 1) {
                    rect.top = bm.M(14.0f);
                    return;
                }
                return;
            case 5:
                o54 o54Var = (o54) obj;
                b44 b44Var = o54Var.Q;
                if (view instanceof rdb) {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.T(view) + 1 > o54Var.S.F && !dlc.h(o54Var.d1).p() && !o54Var.V0) {
                        rect.top = bm.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof dg9) && !(view instanceof g44)) {
                    if (view instanceof mf0) {
                        rect.bottom = bm.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -b44Var.getPaddingLeft();
                    rect.right = -b44Var.getPaddingRight();
                    if (view instanceof g44) {
                        rect.top = bm.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                x22 x22Var = (x22) obj;
                int i6 = x22Var.b;
                if ((view.getLayoutParams() instanceof zb5) && ((zb5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = x22Var.b;
                }
                rect.set(0, 0, i6, i);
                return;
            case 7:
                if (RecyclerView.T(view) == ((lc7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    return;
                }
                return;
            case 8:
                super.d(rect, view, recyclerView, bh9Var);
                bp7 bp7Var = (bp7) obj;
                if (RecyclerView.T(view) == bp7Var.T1.size()) {
                    rect.bottom = bp7Var.c2;
                    return;
                }
                return;
            case 9:
                int T = RecyclerView.T(view);
                qc8 qc8Var = (qc8) obj;
                int i7 = qc8Var.c0;
                if (T >= i7) {
                    int i8 = qc8Var.g0;
                    if (T < i7 + i8) {
                        int i9 = T - i7;
                        int i10 = i9 / 3;
                        if (i10 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i10 == (i8 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i11 = i9 % 3;
                        if (i11 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i11 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2;
                        if (z2) {
                            i3 = bm.M(8.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.bottom = i3;
                        if (z3) {
                            i4 = bm.M(10.0f);
                        } else {
                            i4 = 0;
                        }
                        rect.left = i4;
                        if (z4) {
                            i5 = bm.M(10.0f);
                        }
                        rect.right = i5;
                        return;
                    }
                    return;
                }
                return;
            case 10:
                super.d(rect, view, recyclerView, bh9Var);
                rba rbaVar = (rba) obj;
                if (RecyclerView.T(view) == rbaVar.U1.size()) {
                    rect.bottom = rbaVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, bh9Var);
                ylc ylcVar = (ylc) obj;
                if (RecyclerView.T(view) == ylcVar.W1.size()) {
                    rect.bottom = ylcVar.g2;
                    return;
                }
                return;
        }
    }
}
