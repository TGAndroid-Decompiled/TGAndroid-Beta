package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class he5 extends yf9 {
    public final xe5 a;

    public he5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        xe5 xe5Var = this.a;
        ge5 ge5Var = xe5Var.F1;
        if (i == 0) {
            int M = bm.M(74.0f);
            ge5Var.getChildAt(0);
            if ((xe5Var.o2 - M) + xe5Var.r0 < a.getCurrentActionBarHeight() && ge5Var.canScrollVertically(1) && (re9Var = (re9) ge5Var.L(0)) != null) {
                View view = re9Var.a;
                if (view.getTop() > 0) {
                    ge5Var.A0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        zl5 zl5Var = xe5Var.b2;
        if (zl5Var != null) {
            zl5Var.a();
        }
        zl5 zl5Var2 = xe5Var.c2;
        if (zl5Var2 != null) {
            zl5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ue2 ue2Var;
        xe5 xe5Var = this.a;
        if (xe5Var.F1.getChildCount() > 0 && (ue2Var = xe5Var.P2) != null) {
            if (!ue2Var.u && !ue2Var.t && xe5Var.N1.M0() > xe5Var.E1.G - 5) {
                xe5Var.P2.l(false);
            }
            xe5Var.A1();
            xe5Var.b.invalidate();
        }
    }
}
