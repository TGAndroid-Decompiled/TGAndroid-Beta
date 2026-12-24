package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class il5 extends lp9 {
    public final yl5 a;

    public il5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        yl5 yl5Var = this.a;
        hl5 hl5Var = yl5Var.I1;
        if (i == 0) {
            int M = cn.M(74.0f);
            hl5Var.getChildAt(0);
            if ((yl5Var.r2 - M) + yl5Var.u0 < a.getCurrentActionBarHeight() && hl5Var.canScrollVertically(1) && (eo9Var = (eo9) hl5Var.N(0)) != null) {
                View view = eo9Var.a;
                if (view.getTop() > 0) {
                    hl5Var.C0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        xs5 xs5Var = yl5Var.e2;
        if (xs5Var != null) {
            xs5Var.a();
        }
        xs5 xs5Var2 = yl5Var.f2;
        if (xs5Var2 != null) {
            xs5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fh2 fh2Var;
        yl5 yl5Var = this.a;
        if (yl5Var.I1.getChildCount() > 0 && (fh2Var = yl5Var.S2) != null) {
            if (!fh2Var.u && !fh2Var.t && yl5Var.Q1.M0() > yl5Var.H1.J - 5) {
                yl5Var.S2.l(false);
            }
            yl5Var.B1();
            yl5Var.b.invalidate();
        }
    }
}
