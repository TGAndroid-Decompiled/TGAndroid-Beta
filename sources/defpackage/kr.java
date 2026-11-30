package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class kr extends db9 {
    public final byte a;
    public final Object b;

    public kr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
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
                or orVar = (or) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = hl.M(18.0f);
                }
                if (b2 == orVar.getAdapter().b() - 1) {
                    rect.right = hl.M(18.0f);
                    return;
                }
                int b3 = orVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((orVar.getWidth() - hl.M(36.0f)) - (hl.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = hl.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = hl.M(4.0f);
                    return;
                }
                return;
            case 2:
                on3 on3Var = (on3) obj;
                if (on3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) on3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((tw3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = hl.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = hl.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof wy3;
                hw hwVar = ((xy3) obj).q1;
                if (z5) {
                    rect.left = -hwVar.getPaddingLeft();
                    rect.right = -hwVar.getPaddingRight();
                    return;
                }
                hwVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = hl.M(14.0f);
                    return;
                }
                return;
            case 5:
                a34 a34Var = (a34) obj;
                n14 n14Var = a34Var.Q;
                if (view instanceof p7b) {
                    rect.left = hl.M(5.0f);
                    rect.right = hl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > a34Var.S.F && !wec.h(a34Var.d1).p() && !a34Var.V0) {
                        rect.top = hl.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof ra9) && !(view instanceof s14)) {
                    if (view instanceof de0) {
                        rect.bottom = hl.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -n14Var.getPaddingLeft();
                    rect.right = -n14Var.getPaddingRight();
                    if (view instanceof s14) {
                        rect.top = hl.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((j87) obj).c.size() - 1) {
                    rect.bottom = hl.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, rb9Var);
                bl7 bl7Var = (bl7) obj;
                if (RecyclerView.S(view) == bl7Var.X1.size()) {
                    rect.bottom = bl7Var.g2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                g78 g78Var = (g78) obj;
                int i5 = g78Var.c0;
                if (S >= i5) {
                    int i6 = g78Var.g0;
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
                            i = hl.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = hl.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = hl.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = hl.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, rb9Var);
                l6a l6aVar = (l6a) obj;
                if (RecyclerView.S(view) == l6aVar.Y1.size()) {
                    rect.bottom = l6aVar.k2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, rb9Var);
                qfc qfcVar = (qfc) obj;
                if (RecyclerView.S(view) == qfcVar.a2.size()) {
                    rect.bottom = qfcVar.k2;
                    return;
                }
                return;
        }
    }
}
