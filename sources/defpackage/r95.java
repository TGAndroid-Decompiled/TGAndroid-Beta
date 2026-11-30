package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class r95 extends da9 {
    public final ha5 a;

    public r95(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        ha5 ha5Var = this.a;
        q95 q95Var = ha5Var.J1;
        if (i == 0) {
            int M = gl.M(74.0f);
            q95Var.getChildAt(0);
            if ((ha5Var.s2 - M) + ha5Var.t0 < a.getCurrentActionBarHeight() && q95Var.canScrollVertically(1) && (v89Var = (v89) q95Var.L(0)) != null) {
                View view = v89Var.a;
                if (view.getTop() > 0) {
                    q95Var.z0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        kh5 kh5Var = ha5Var.f2;
        if (kh5Var != null) {
            kh5Var.a();
        }
        kh5 kh5Var2 = ha5Var.g2;
        if (kh5Var2 != null) {
            kh5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dd2 dd2Var;
        ha5 ha5Var = this.a;
        if (ha5Var.J1.getChildCount() > 0 && (dd2Var = ha5Var.T2) != null) {
            if (!dd2Var.u && !dd2Var.t && ha5Var.R1.M0() > ha5Var.I1.G - 5) {
                ha5Var.T2.l(false);
            }
            ha5Var.G1();
            ha5Var.b.invalidate();
        }
    }
}
