package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class aj3 implements Runnable {
    public final byte a;
    public final al3 b;

    public aj3(al3 al3Var, byte b) {
        this.a = b;
        this.b = al3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        al3 al3Var = this.b;
        switch (b) {
            case 0:
                al3Var.d.f();
                return;
            case 1:
                bl3 bl3Var = al3Var.L;
                xk3 xk3Var = al3Var.a;
                if (xk3Var != null && xk3Var.getScrollState() == 0 && al3Var.a.getChildCount() > 0 && al3Var.a.getLayoutManager() != null) {
                    if (al3Var.s == 0 && bl3Var.y3() && al3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = bl3Var.O;
                    v66 v66Var = (v66) al3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < al3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(al3Var.a.getChildAt(i4));
                        View childAt = al3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - al3Var.a.getPaddingTop();
                        if (bl3Var.L) {
                            f = 0.0f;
                        }
                        if (al3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((al3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            v66Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                al3Var.d.S(al3Var.J);
                al3Var.L.R = true;
                xk3 xk3Var2 = al3Var.a;
                xk3Var2.k3 = true;
                al3Var.I = false;
                xk3Var2.invalidate();
                return;
        }
    }
}
