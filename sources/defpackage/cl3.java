package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cl3 implements Runnable {
    public final byte a;
    public final zm3 b;

    public cl3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.d.f();
                return;
            case 1:
                an3 an3Var = zm3Var.O;
                wm3 wm3Var = zm3Var.a;
                if (wm3Var != null && wm3Var.getScrollState() == 0 && zm3Var.a.getChildCount() > 0 && zm3Var.a.getLayoutManager() != null) {
                    if (zm3Var.s == 0 && an3Var.F3() && zm3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = an3Var.R;
                    xb6 xb6Var = (xb6) zm3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < zm3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(zm3Var.a.getChildAt(i4));
                        View childAt = zm3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - zm3Var.a.getPaddingTop();
                        if (an3Var.O) {
                            f = 0.0f;
                        }
                        if (zm3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((zm3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            xb6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                zm3Var.d.S(zm3Var.M);
                zm3Var.O.U = true;
                wm3 wm3Var2 = zm3Var.a;
                wm3Var2.n3 = true;
                zm3Var.L = false;
                wm3Var2.invalidate();
                return;
        }
    }
}
