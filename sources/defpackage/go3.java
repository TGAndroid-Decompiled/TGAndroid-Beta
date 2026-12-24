package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class go3 implements Runnable {
    public final byte a;
    public final fq3 b;

    public go3(fq3 fq3Var, byte b) {
        this.a = b;
        this.b = fq3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        fq3 fq3Var = this.b;
        switch (b) {
            case 0:
                fq3Var.d.f();
                return;
            case 1:
                gq3 gq3Var = fq3Var.O;
                cq3 cq3Var = fq3Var.a;
                if (cq3Var != null && cq3Var.getScrollState() == 0 && fq3Var.a.getChildCount() > 0 && fq3Var.a.getLayoutManager() != null) {
                    if (fq3Var.s == 0 && gq3Var.F3() && fq3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = gq3Var.R;
                    di6 di6Var = (di6) fq3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < fq3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(fq3Var.a.getChildAt(i4));
                        View childAt = fq3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - fq3Var.a.getPaddingTop();
                        if (gq3Var.O) {
                            f = 0.0f;
                        }
                        if (fq3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((fq3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            di6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                fq3Var.d.S(fq3Var.M);
                fq3Var.O.U = true;
                cq3 cq3Var2 = fq3Var.a;
                cq3Var2.n3 = true;
                fq3Var.L = false;
                cq3Var2.invalidate();
                return;
        }
    }
}
