package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ci3 implements Runnable {
    public final byte a;
    public final ck3 b;

    public ci3(ck3 ck3Var, byte b) {
        this.a = b;
        this.b = ck3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        ck3 ck3Var = this.b;
        switch (b) {
            case 0:
                ck3Var.d.f();
                return;
            case 1:
                dk3 dk3Var = ck3Var.L;
                zj3 zj3Var = ck3Var.a;
                if (zj3Var != null && zj3Var.getScrollState() == 0 && ck3Var.a.getChildCount() > 0 && ck3Var.a.getLayoutManager() != null) {
                    if (ck3Var.s == 0 && dk3Var.x3() && ck3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = dk3Var.O;
                    a66 a66Var = (a66) ck3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < ck3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(ck3Var.a.getChildAt(i4));
                        View childAt = ck3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - ck3Var.a.getPaddingTop();
                        if (dk3Var.L) {
                            f = 0.0f;
                        }
                        if (ck3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((ck3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            a66Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ck3Var.d.S(ck3Var.J);
                ck3Var.L.R = true;
                zj3 zj3Var2 = ck3Var.a;
                zj3Var2.k3 = true;
                ck3Var.I = false;
                zj3Var2.invalidate();
                return;
        }
    }
}
