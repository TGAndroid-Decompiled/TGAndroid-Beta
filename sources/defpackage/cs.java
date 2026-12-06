package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cs extends oe9 {
    public final byte a;
    public final Object b;

    public cs(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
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
                gs gsVar = (gs) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = ul.M(18.0f);
                }
                if (b2 == gsVar.getAdapter().b() - 1) {
                    rect.right = ul.M(18.0f);
                    return;
                }
                int b3 = gsVar.getAdapter().b();
                if (b3 == 4) {
                    rect.right = ((gsVar.getWidth() - ul.M(36.0f)) - (ul.M(58.0f) * b3)) / (b3 - 1);
                    return;
                } else {
                    rect.right = ul.M(24.0f);
                    return;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = ul.M(4.0f);
                    return;
                }
                return;
            case 2:
                ip3 ip3Var = (ip3) obj;
                if (ip3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) ip3Var.G0;
                    return;
                }
                return;
            case 3:
                if (!((ry3) obj).e.C1(RecyclerView.S(view))) {
                    i4 = ul.M(4.0f);
                }
                rect.right = i4;
                rect.bottom = ul.M(4.0f);
                return;
            case 4:
                boolean z5 = view instanceof s04;
                zw zwVar = ((t04) obj).m1;
                if (z5) {
                    rect.left = -zwVar.getPaddingLeft();
                    rect.right = -zwVar.getPaddingRight();
                    return;
                }
                zwVar.getClass();
                if (RecyclerView.S(view) == 1) {
                    rect.top = ul.M(14.0f);
                    return;
                }
                return;
            case 5:
                w44 w44Var = (w44) obj;
                j34 j34Var = w44Var.Q;
                if (view instanceof kbb) {
                    rect.left = ul.M(5.0f);
                    rect.right = ul.M(5.0f);
                    if (RecyclerView.S(view) + 1 > w44Var.S.F && !uic.h(w44Var.d1).p() && !w44Var.V0) {
                        rect.top = ul.M(10.0f);
                        return;
                    }
                    return;
                } else if (!(view instanceof ce9) && !(view instanceof o34)) {
                    if (view instanceof gf0) {
                        rect.bottom = ul.M(12.0f);
                        return;
                    }
                    return;
                } else {
                    rect.left = -j34Var.getPaddingLeft();
                    rect.right = -j34Var.getPaddingRight();
                    if (view instanceof o34) {
                        rect.top = ul.M(8.0f);
                        return;
                    }
                    return;
                }
            case 6:
                if (RecyclerView.S(view) == ((ua7) obj).c.size() - 1) {
                    rect.bottom = ul.M(4.0f);
                    return;
                }
                return;
            case 7:
                super.d(rect, view, recyclerView, bf9Var);
                in7 in7Var = (in7) obj;
                if (RecyclerView.S(view) == in7Var.T1.size()) {
                    rect.bottom = in7Var.c2;
                    return;
                }
                return;
            case 8:
                int S = RecyclerView.S(view);
                pa8 pa8Var = (pa8) obj;
                int i5 = pa8Var.c0;
                if (S >= i5) {
                    int i6 = pa8Var.g0;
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
                            i = ul.M(8.0f);
                        } else {
                            i = 0;
                        }
                        rect.top = i;
                        if (z2) {
                            i2 = ul.M(8.0f);
                        } else {
                            i2 = 0;
                        }
                        rect.bottom = i2;
                        if (z3) {
                            i3 = ul.M(10.0f);
                        } else {
                            i3 = 0;
                        }
                        rect.left = i3;
                        if (z4) {
                            i4 = ul.M(10.0f);
                        }
                        rect.right = i4;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                super.d(rect, view, recyclerView, bf9Var);
                w9a w9aVar = (w9a) obj;
                if (RecyclerView.S(view) == w9aVar.U1.size()) {
                    rect.bottom = w9aVar.g2;
                    return;
                }
                return;
            default:
                super.d(rect, view, recyclerView, bf9Var);
                pjc pjcVar = (pjc) obj;
                if (RecyclerView.S(view) == pjcVar.W1.size()) {
                    rect.bottom = pjcVar.g2;
                    return;
                }
                return;
        }
    }
}
