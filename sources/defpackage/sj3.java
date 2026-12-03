package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sj3 implements Runnable {
    public final byte a;
    public final rl3 b;

    public sj3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.d.f();
                return;
            case 1:
                sl3 sl3Var = rl3Var.L;
                ol3 ol3Var = rl3Var.a;
                if (ol3Var != null && ol3Var.getScrollState() == 0 && rl3Var.a.getChildCount() > 0 && rl3Var.a.getLayoutManager() != null) {
                    if (rl3Var.s == 0 && sl3Var.y3() && rl3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = sl3Var.O;
                    w86 w86Var = (w86) rl3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < rl3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(rl3Var.a.getChildAt(i4));
                        View childAt = rl3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - rl3Var.a.getPaddingTop();
                        if (sl3Var.L) {
                            f = 0.0f;
                        }
                        if (rl3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((rl3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            w86Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                rl3Var.d.S(rl3Var.J);
                rl3Var.L.R = true;
                ol3 ol3Var2 = rl3Var.a;
                ol3Var2.k3 = true;
                rl3Var.I = false;
                ol3Var2.invalidate();
                return;
        }
    }
}
