package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class nk3 implements Runnable {
    public final byte a;
    public final nm3 b;

    public nk3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.d.f();
                return;
            case 1:
                om3 om3Var = nm3Var.L;
                km3 km3Var = nm3Var.a;
                if (km3Var != null && km3Var.getScrollState() == 0 && nm3Var.a.getChildCount() > 0 && nm3Var.a.getLayoutManager() != null) {
                    if (nm3Var.s == 0 && om3Var.y3() && nm3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = om3Var.O;
                    cc6 cc6Var = (cc6) nm3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < nm3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(nm3Var.a.getChildAt(i4));
                        View childAt = nm3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - nm3Var.a.getPaddingTop();
                        if (om3Var.L) {
                            f = 0.0f;
                        }
                        if (nm3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((nm3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            cc6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                nm3Var.d.S(nm3Var.J);
                nm3Var.L.R = true;
                km3 km3Var2 = nm3Var.a;
                km3Var2.k3 = true;
                nm3Var.I = false;
                km3Var2.invalidate();
                return;
        }
    }
}
