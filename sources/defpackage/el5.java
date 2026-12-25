package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class el5 extends lo9 {
    public final ul5 a;

    public el5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        ul5 ul5Var = this.a;
        dl5 dl5Var = ul5Var.I1;
        if (i == 0) {
            int M = cn.M(74.0f);
            dl5Var.getChildAt(0);
            if ((ul5Var.r2 - M) + ul5Var.u0 < a.getCurrentActionBarHeight() && dl5Var.canScrollVertically(1) && (en9Var = (en9) dl5Var.N(0)) != null) {
                View view = en9Var.a;
                if (view.getTop() > 0) {
                    dl5Var.C0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        ts5 ts5Var = ul5Var.e2;
        if (ts5Var != null) {
            ts5Var.a();
        }
        ts5 ts5Var2 = ul5Var.f2;
        if (ts5Var2 != null) {
            ts5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dh2 dh2Var;
        ul5 ul5Var = this.a;
        if (ul5Var.I1.getChildCount() > 0 && (dh2Var = ul5Var.S2) != null) {
            if (!dh2Var.u && !dh2Var.t && ul5Var.Q1.M0() > ul5Var.H1.J - 5) {
                ul5Var.S2.l(false);
            }
            ul5Var.B1();
            ul5Var.b.invalidate();
        }
    }
}
