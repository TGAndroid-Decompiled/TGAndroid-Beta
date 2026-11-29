package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ks extends ga9 {
    public final byte a;
    public final Object b;

    public ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        byte b = this.a;
        int i4 = 0;
        boolean z4 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                os osVar = (os) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = hm.L(18.0f);
                }
                if (b2 == osVar.getAdapter().b() - 1) {
                    rect.right = hm.L(18.0f);
                    return;
                }
                int b3 = osVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((osVar.getWidth() - hm.L(36.0f)) - (hm.L(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = hm.L(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = hm.L(4.0f);
                    return;
                }
                return;
            case 2:
                io3 io3Var = (io3) obj;
                if (io3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) io3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((ox3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = hm.L(4.0f);
                }
                rect.right = i4;
                rect.bottom = hm.L(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof pz3;
                hx hxVar = ((qz3) obj).q1;
                if (z5) {
                    rect.left = -hxVar.getPaddingLeft();
                    rect.right = -hxVar.getPaddingRight();
                    return;
                }
                hxVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = hm.L(14.0f);
                    return;
                }
                return;
            case 5:
                t34 t34Var = (t34) obj;
                g24 g24Var = t34Var.Q;
                if (view instanceof q6b) {
                    rect.left = hm.L(5.0f);
                    rect.right = hm.L(5.0f);
                    if (RecyclerView.S(view) + 1 > t34Var.S.F && !aec.h(t34Var.d1).p() && !t34Var.V0) {
                        rect.top = hm.L(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof u99) && !(view instanceof l24)) {
                    if (view instanceof df0) {
                        rect.bottom = hm.L(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -g24Var.getPaddingLeft();
                    rect.right = -g24Var.getPaddingRight();
                    if (view instanceof l24) {
                        rect.top = hm.L(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((b87) obj).c.size() - 1) {
                    rect.bottom = hm.L(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, ua9Var);
                uk7 uk7Var = (uk7) obj;
                if (RecyclerView.S(view) == uk7Var.X1.size()) {
                    rect.bottom = uk7Var.g2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                i68 i68Var = (i68) obj;
                int i5 = i68Var.c0;
                if (S >= i5) {
                    int i6 = i68Var.g0;
                    if (S < i5 + i6) {
                        int i7 = S - i5;
                        int i8 = i7 / 3;
                        if (i8 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i8 == (i6 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i9 = i7 % 3;
                        if (i9 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i9 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i = hm.L(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = hm.L(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = hm.L(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = hm.L(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, ua9Var);
                l5a l5aVar = (l5a) obj;
                if (RecyclerView.S(view) == l5aVar.Y1.size()) {
                    rect.bottom = l5aVar.k2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, ua9Var);
                uec uecVar = (uec) obj;
                if (RecyclerView.S(view) == uecVar.a2.size()) {
                    rect.bottom = uecVar.k2;
                    return;
                }
                return;
        }
    }
}
