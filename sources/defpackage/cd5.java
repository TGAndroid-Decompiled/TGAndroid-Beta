package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class cd5 extends ue9 {
    public final td5 a;

    public cd5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        td5 td5Var = this.a;
        bd5 bd5Var = td5Var.F1;
        if (i == 0) {
            int M = ul.M(74.0f);
            bd5Var.getChildAt(0);
            if ((td5Var.o2 - M) + td5Var.r0 < a.getCurrentActionBarHeight() && bd5Var.canScrollVertically(1) && (md9Var = (md9) bd5Var.L(0)) != null) {
                View view = md9Var.a;
                if (view.getTop() > 0) {
                    bd5Var.A0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        vk5 vk5Var = td5Var.b2;
        if (vk5Var != null) {
            vk5Var.a();
        }
        vk5 vk5Var2 = td5Var.c2;
        if (vk5Var2 != null) {
            vk5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qe2 qe2Var;
        td5 td5Var = this.a;
        if (td5Var.F1.getChildCount() > 0 && (qe2Var = td5Var.P2) != null) {
            if (!qe2Var.u && !qe2Var.t && td5Var.N1.M0() > td5Var.E1.G - 5) {
                td5Var.P2.l(false);
            }
            td5Var.A1();
            td5Var.b.invalidate();
        }
    }
}
