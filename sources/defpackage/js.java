package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class js extends sf9 {
    public final byte a;
    public final Object b;

    public js(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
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
                ns nsVar = (ns) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = bm.M(18.0f);
                }
                if (b2 == nsVar.getAdapter().b() - 1) {
                    rect.right = bm.M(18.0f);
                    return;
                }
                int b3 = nsVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((nsVar.getWidth() - bm.M(36.0f)) - (bm.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = bm.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    return;
                }
                return;
            case 2:
                lp3 lp3Var = (lp3) obj;
                if (lp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) lp3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((vy3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = bm.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = bm.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof x04;
                ex exVar = ((y04) obj).m1;
                if (z5) {
                    rect.left = -exVar.getPaddingLeft();
                    rect.right = -exVar.getPaddingRight();
                    return;
                }
                exVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = bm.M(14.0f);
                    return;
                }
                return;
            case 5:
                a54 a54Var = (a54) obj;
                n34 n34Var = a54Var.Q;
                if (view instanceof fcb) {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.S(view) + 1 > a54Var.S.F && !njc.h(a54Var.d1).p() && !a54Var.V0) {
                        rect.top = bm.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof hf9) && !(view instanceof s34)) {
                    if (view instanceof lf0) {
                        rect.bottom = bm.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -n34Var.getPaddingLeft();
                    rect.right = -n34Var.getPaddingRight();
                    if (view instanceof s34) {
                        rect.top = bm.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((zb7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, fg9Var);
                po7 po7Var = (po7) obj;
                if (RecyclerView.S(view) == po7Var.T1.size()) {
                    rect.bottom = po7Var.c2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                ub8 ub8Var = (ub8) obj;
                int i5 = ub8Var.c0;
                if (S >= i5) {
                    int i6 = ub8Var.g0;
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
                            i = bm.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = bm.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = bm.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = bm.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, fg9Var);
                raa raaVar = (raa) obj;
                if (RecyclerView.S(view) == raaVar.U1.size()) {
                    rect.bottom = raaVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, fg9Var);
                ikc ikcVar = (ikc) obj;
                if (RecyclerView.S(view) == ikcVar.W1.size()) {
                    rect.bottom = ikcVar.g2;
                    return;
                }
                return;
        }
    }
}
