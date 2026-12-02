package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class nc5 extends fd9 {
    public final ed5 a;

    public nc5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        ed5 ed5Var = this.a;
        mc5 mc5Var = ed5Var.F1;
        if (i == 0) {
            int M = ol.M(74.0f);
            mc5Var.getChildAt(0);
            if ((ed5Var.o2 - M) + ed5Var.r0 < a.getCurrentActionBarHeight() && mc5Var.canScrollVertically(1) && (wb9Var = (wb9) mc5Var.L(0)) != null) {
                View view = wb9Var.a;
                if (view.getTop() > 0) {
                    mc5Var.A0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        gk5 gk5Var = ed5Var.b2;
        if (gk5Var != null) {
            gk5Var.a();
        }
        gk5 gk5Var2 = ed5Var.c2;
        if (gk5Var2 != null) {
            gk5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        le2 le2Var;
        ed5 ed5Var = this.a;
        if (ed5Var.F1.getChildCount() > 0 && (le2Var = ed5Var.P2) != null) {
            if (!le2Var.u && !le2Var.t && ed5Var.N1.M0() > ed5Var.E1.G - 5) {
                ed5Var.P2.l(false);
            }
            ed5Var.A1();
            ed5Var.b.invalidate();
        }
    }
}
