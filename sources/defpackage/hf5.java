package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class hf5 extends xg9 {
    public final xf5 a;

    public hf5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        qf9 qf9Var;
        xf5 xf5Var = this.a;
        gf5 gf5Var = xf5Var.F1;
        if (i == 0) {
            int M = bm.M(74.0f);
            gf5Var.getChildAt(0);
            if ((xf5Var.o2 - M) + xf5Var.r0 < a.getCurrentActionBarHeight() && gf5Var.canScrollVertically(1) && (qf9Var = (qf9) gf5Var.M(0)) != null) {
                View view = qf9Var.a;
                if (view.getTop() > 0) {
                    gf5Var.B0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        ym5 ym5Var = xf5Var.b2;
        if (ym5Var != null) {
            ym5Var.a();
        }
        ym5 ym5Var2 = xf5Var.c2;
        if (ym5Var2 != null) {
            ym5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ze2 ze2Var;
        xf5 xf5Var = this.a;
        if (xf5Var.F1.getChildCount() > 0 && (ze2Var = xf5Var.P2) != null) {
            if (!ze2Var.u && !ze2Var.t && xf5Var.N1.M0() > xf5Var.E1.G - 5) {
                xf5Var.P2.l(false);
            }
            xf5Var.A1();
            xf5Var.b.invalidate();
        }
    }
}
