package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ak3 implements Runnable {
    public final byte a;
    public final zl3 b;

    public ak3(zl3 zl3Var, byte b) {
        this.a = b;
        this.b = zl3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        zl3 zl3Var = this.b;
        switch (b) {
            case 0:
                zl3Var.d.f();
                return;
            case 1:
                am3 am3Var = zl3Var.L;
                wl3 wl3Var = zl3Var.a;
                if (wl3Var != null && wl3Var.getScrollState() == 0 && zl3Var.a.getChildCount() > 0 && zl3Var.a.getLayoutManager() != null) {
                    if (zl3Var.s == 0 && am3Var.y3() && zl3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = am3Var.O;
                    pa6 pa6Var = (pa6) zl3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < zl3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(zl3Var.a.getChildAt(i4));
                        View childAt = zl3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - zl3Var.a.getPaddingTop();
                        if (am3Var.L) {
                            f = 0.0f;
                        }
                        if (zl3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((zl3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            pa6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                zl3Var.d.S(zl3Var.J);
                zl3Var.L.R = true;
                wl3 wl3Var2 = zl3Var.a;
                wl3Var2.l3 = true;
                zl3Var.I = false;
                wl3Var2.invalidate();
                return;
        }
    }
}
