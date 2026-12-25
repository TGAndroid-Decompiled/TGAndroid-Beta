package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class mt extends fo9 {
    public final byte a;
    public final Object b;

    public mt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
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
                qt qtVar = (qt) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = cn.M(18.0f);
                }
                if (b2 == qtVar.getAdapter().b() - 1) {
                    rect.right = cn.M(18.0f);
                    return;
                }
                int b3 = qtVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((qtVar.getWidth() - cn.M(36.0f)) - (cn.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = cn.M(24.0f);
                    return;
                }
            case 1:
                cu0 cu0Var = (cu0) obj;
                if (view instanceof d1b) {
                    cu0Var.a((d1b) view);
                    int i6 = cu0Var.f.b;
                    rect.set(0, 0, i6, i6);
                    return;
                }
                rect.left = 0;
                rect.top = 0;
                rect.bottom = 0;
                rect.right = 0;
                return;
            case 2:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = cn.M(4.0f);
                    return;
                }
                return;
            case 3:
                st3 st3Var = (st3) obj;
                if (st3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) st3Var.J0;
                    return;
                }
                return;
            case 4:
                if (!((k34) obj).e.C1(RecyclerView.U(view))) {
                    i5 = cn.M(4.0f);
                }
                rect.right = i5;
                rect.bottom = cn.M(4.0f);
                return;
            case 5:
                boolean z5 = view instanceof l54;
                hy hyVar = ((m54) obj).p1;
                if (z5) {
                    rect.left = -hyVar.getPaddingLeft();
                    rect.right = -hyVar.getPaddingRight();
                    return;
                }
                hyVar.getClass();
                if (RecyclerView.U(view) == 1) {
                    rect.top = cn.M(14.0f);
                    return;
                }
                return;
            case 6:
                n94 n94Var = (n94) obj;
                a84 a84Var = n94Var.T;
                if (view instanceof lmb) {
                    rect.left = cn.M(5.0f);
                    rect.right = cn.M(5.0f);
                    if (RecyclerView.U(view) + 1 > n94Var.V.I && !yuc.h(n94Var.g1).p() && !n94Var.Y0) {
                        rect.top = cn.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof un9) && !(view instanceof f84)) {
                    if (view instanceof yg0) {
                        rect.bottom = cn.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -a84Var.getPaddingLeft();
                    rect.right = -a84Var.getPaddingRight();
                    if (view instanceof f84) {
                        rect.top = cn.M(8.0f);
                        return;
                    }
                    return;
                }
            case 7:
                u42 u42Var = (u42) obj;
                int i7 = u42Var.b;
                if ((view.getLayoutParams() instanceof vh5) && ((vh5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = u42Var.b;
                }
                rect.set(0, 0, i7, i);
                return;
            case 8:
                if (RecyclerView.U(view) == ((aj7) obj).c.size() - 1) {
                    rect.bottom = cn.M(4.0f);
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, so9Var);
                wv7 wv7Var = (wv7) obj;
                if (RecyclerView.U(view) == wv7Var.W1.size()) {
                    rect.bottom = wv7Var.f2;
                    return;
                }
                return;
            case 10:
                int U = RecyclerView.U(view);
                vj8 vj8Var = (vj8) obj;
                int i8 = vj8Var.f0;
                if (U >= i8) {
                    int i9 = vj8Var.j0;
                    if (U < i8 + i9) {
                        int i10 = U - i8;
                        int i11 = i10 / 3;
                        if (i11 == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i11 == (i9 - 1) / 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int i12 = i10 % 3;
                        if (i12 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i12 != 2) {
                            z4 = false;
                        }
                        if (z) {
                            i2 = cn.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.top = i2;
                        if (z2) {
                            i3 = cn.M(8.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.bottom = i3;
                        if (z3) {
                            i4 = cn.M(10.0f);
                        } else {
                            i4 = 0;
                        }
                        rect.left = i4;
                        if (z4) {
                            i5 = cn.M(10.0f);
                        }
                        rect.right = i5;
                        return;
                    }
                    return;
                }
                return;
            case 11:
                super.d(rect, view, recyclerView, so9Var);
                fka fkaVar = (fka) obj;
                if (RecyclerView.U(view) == fkaVar.X1.size()) {
                    rect.bottom = fkaVar.j2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, so9Var);
                svc svcVar = (svc) obj;
                if (RecyclerView.U(view) == svcVar.Z1.size()) {
                    rect.bottom = svcVar.j2;
                    return;
                }
                return;
        }
    }
}
