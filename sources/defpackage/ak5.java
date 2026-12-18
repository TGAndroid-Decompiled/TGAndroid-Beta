package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class ak5 extends sn9 {
    public final rk5 a;

    public ak5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        rk5 rk5Var = this.a;
        zj5 zj5Var = rk5Var.I1;
        if (i == 0) {
            int M = cm.M(74.0f);
            zj5Var.getChildAt(0);
            if ((rk5Var.r2 - M) + rk5Var.u0 < a.getCurrentActionBarHeight() && zj5Var.canScrollVertically(1) && (lm9Var = (lm9) zj5Var.N(0)) != null) {
                View view = lm9Var.a;
                if (view.getTop() > 0) {
                    zj5Var.C0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        qr5 qr5Var = rk5Var.e2;
        if (qr5Var != null) {
            qr5Var.a();
        }
        qr5 qr5Var2 = rk5Var.f2;
        if (qr5Var2 != null) {
            qr5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bg2 bg2Var;
        rk5 rk5Var = this.a;
        if (rk5Var.I1.getChildCount() > 0 && (bg2Var = rk5Var.S2) != null) {
            if (!bg2Var.u && !bg2Var.t && rk5Var.Q1.M0() > rk5Var.H1.J - 5) {
                rk5Var.S2.l(false);
            }
            rk5Var.A1();
            rk5Var.b.invalidate();
        }
    }
}
