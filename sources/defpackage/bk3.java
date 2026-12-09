package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bk3 implements Runnable {
    public final byte a;
    public final am3 b;

    public bk3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.d.f();
                return;
            case 1:
                bm3 bm3Var = am3Var.L;
                xl3 xl3Var = am3Var.a;
                if (xl3Var != null && xl3Var.getScrollState() == 0 && am3Var.a.getChildCount() > 0 && am3Var.a.getLayoutManager() != null) {
                    if (am3Var.s == 0 && bm3Var.x3() && am3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = bm3Var.O;
                    ra6 ra6Var = (ra6) am3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < am3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(am3Var.a.getChildAt(i4));
                        View childAt = am3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - am3Var.a.getPaddingTop();
                        if (bm3Var.L) {
                            f = 0.0f;
                        }
                        if (am3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((am3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            ra6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                am3Var.d.S(am3Var.J);
                am3Var.L.R = true;
                xl3 xl3Var2 = am3Var.a;
                xl3Var2.l3 = true;
                am3Var.I = false;
                xl3Var2.invalidate();
                return;
        }
    }
}
