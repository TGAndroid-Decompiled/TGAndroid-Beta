package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lj3 implements Runnable {
    public final byte a;
    public final il3 b;

    public lj3(il3 il3Var, byte b) {
        this.a = b;
        this.b = il3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        il3 il3Var = this.b;
        switch (b) {
            case 0:
                il3Var.d.f();
                return;
            case 1:
                jl3 jl3Var = il3Var.O;
                fl3 fl3Var = il3Var.a;
                if (fl3Var != null && fl3Var.getScrollState() == 0 && il3Var.a.getChildCount() > 0 && il3Var.a.getLayoutManager() != null) {
                    if (il3Var.s == 0 && jl3Var.F3() && il3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = jl3Var.R;
                    l86 l86Var = (l86) il3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < il3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(il3Var.a.getChildAt(i4));
                        View childAt = il3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - il3Var.a.getPaddingTop();
                        if (jl3Var.O) {
                            f = 0.0f;
                        }
                        if (il3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((il3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            l86Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                il3Var.d.S(il3Var.M);
                il3Var.O.U = true;
                fl3 fl3Var2 = il3Var.a;
                fl3Var2.n3 = true;
                il3Var.L = false;
                fl3Var2.invalidate();
                return;
        }
    }
}
