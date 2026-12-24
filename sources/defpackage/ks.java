package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ks extends mi9 {
    public final byte a;
    public final Object b;

    public ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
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
                int b2 = recyclerView.W(view).b();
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
                ls0 ls0Var = (ls0) obj;
                if (view instanceof nua) {
                    ls0Var.a((nua) view);
                    int i6 = ls0Var.f.b;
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
                    rect.bottom = bm.M(4.0f);
                    return;
                }
                return;
            case 3:
                cq3 cq3Var = (cq3) obj;
                if (cq3Var.G0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) cq3Var.G0;
                    return;
                }
                return;
            case 4:
                if (!((jz3) obj).e.C1(RecyclerView.U(view))) {
                    i5 = bm.M(4.0f);
                }
                rect.right = i5;
                rect.bottom = bm.M(4.0f);
                return;
            case 5:
                boolean z5 = view instanceof k14;
                ex exVar = ((l14) obj).m1;
                if (z5) {
                    rect.left = -exVar.getPaddingLeft();
                    rect.right = -exVar.getPaddingRight();
                    return;
                }
                exVar.getClass();
                if (RecyclerView.U(view) == 1) {
                    rect.top = bm.M(14.0f);
                    return;
                }
                return;
            case 6:
                n54 n54Var = (n54) obj;
                a44 a44Var = n54Var.Q;
                if (view instanceof pfb) {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > n54Var.S.F && !znc.h(n54Var.d1).p() && !n54Var.V0) {
                        rect.top = bm.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof bi9) && !(view instanceof f44)) {
                    if (view instanceof mf0) {
                        rect.bottom = bm.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -a44Var.getPaddingLeft();
                    rect.right = -a44Var.getPaddingRight();
                    if (view instanceof f44) {
                        rect.top = bm.M(8.0f);
                        return;
                    }
                    return;
                }
            case 7:
                q22 q22Var = (q22) obj;
                int i7 = q22Var.b;
                if ((view.getLayoutParams() instanceof ic5) && ((ic5) view.getLayoutParams()).f != 1) {
                    i = 0;
                } else {
                    i = q22Var.b;
                }
                rect.set(0, 0, i7, i);
                return;
            case 8:
                if (RecyclerView.U(view) == ((pd7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, zi9Var);
                gq7 gq7Var = (gq7) obj;
                if (RecyclerView.U(view) == gq7Var.T1.size()) {
                    rect.bottom = gq7Var.c2;
                    return;
                }
                return;
            case 10:
                int U = RecyclerView.U(view);
                he8 he8Var = (he8) obj;
                int i8 = he8Var.c0;
                if (U >= i8) {
                    int i9 = he8Var.g0;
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
            case 11:
                super.d(rect, view, recyclerView, zi9Var);
                pda pdaVar = (pda) obj;
                if (RecyclerView.U(view) == pdaVar.U1.size()) {
                    rect.bottom = pdaVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, zi9Var);
                toc tocVar = (toc) obj;
                if (RecyclerView.U(view) == tocVar.W1.size()) {
                    rect.bottom = tocVar.g2;
                    return;
                }
                return;
        }
    }
}
