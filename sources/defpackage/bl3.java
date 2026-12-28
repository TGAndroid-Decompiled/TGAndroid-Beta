package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bl3 implements Runnable {
    public final byte a;
    public final ym3 b;

    public bl3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                ym3Var.d.f();
                return;
            case 1:
                zm3 zm3Var = ym3Var.O;
                vm3 vm3Var = ym3Var.a;
                if (vm3Var != null && vm3Var.getScrollState() == 0 && ym3Var.a.getChildCount() > 0 && ym3Var.a.getLayoutManager() != null) {
                    if (ym3Var.s == 0 && zm3Var.F3() && ym3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = zm3Var.R;
                    tb6 tb6Var = (tb6) ym3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < ym3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(ym3Var.a.getChildAt(i4));
                        View childAt = ym3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - ym3Var.a.getPaddingTop();
                        if (zm3Var.O) {
                            f = 0.0f;
                        }
                        if (ym3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((ym3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            tb6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ym3Var.d.S(ym3Var.M);
                ym3Var.O.U = true;
                vm3 vm3Var2 = ym3Var.a;
                vm3Var2.n3 = true;
                ym3Var.L = false;
                vm3Var2.invalidate();
                return;
        }
    }
}
