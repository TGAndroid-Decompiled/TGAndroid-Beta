package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fi3 implements Runnable {
    public final byte a;
    public final fk3 b;

    public fi3(fk3 fk3Var, byte b) {
        this.a = b;
        this.b = fk3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        fk3 fk3Var = this.b;
        switch (b) {
            case 0:
                fk3Var.d.f();
                return;
            case 1:
                gk3 gk3Var = fk3Var.L;
                ck3 ck3Var = fk3Var.a;
                if (ck3Var != null && ck3Var.getScrollState() == 0 && fk3Var.a.getChildCount() > 0 && fk3Var.a.getLayoutManager() != null) {
                    if (fk3Var.s == 0 && gk3Var.x3() && fk3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = gk3Var.O;
                    e76 e76Var = (e76) fk3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < fk3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(fk3Var.a.getChildAt(i4));
                        View childAt = fk3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - fk3Var.a.getPaddingTop();
                        if (gk3Var.L) {
                            f = 0.0f;
                        }
                        if (fk3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((fk3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            e76Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                fk3Var.d.S(fk3Var.J);
                fk3Var.L.R = true;
                ck3 ck3Var2 = fk3Var.a;
                ck3Var2.k3 = true;
                fk3Var.I = false;
                ck3Var2.invalidate();
                return;
        }
    }
}
