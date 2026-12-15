package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class ef5 extends ug9 {
    public final uf5 a;

    public ef5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        nf9 nf9Var;
        uf5 uf5Var = this.a;
        df5 df5Var = uf5Var.F1;
        if (i == 0) {
            int M = bm.M(74.0f);
            df5Var.getChildAt(0);
            if ((uf5Var.o2 - M) + uf5Var.r0 < a.getCurrentActionBarHeight() && df5Var.canScrollVertically(1) && (nf9Var = (nf9) df5Var.M(0)) != null) {
                View view = nf9Var.a;
                if (view.getTop() > 0) {
                    df5Var.B0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        vm5 vm5Var = uf5Var.b2;
        if (vm5Var != null) {
            vm5Var.a();
        }
        vm5 vm5Var2 = uf5Var.c2;
        if (vm5Var2 != null) {
            vm5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ze2 ze2Var;
        uf5 uf5Var = this.a;
        if (uf5Var.F1.getChildCount() > 0 && (ze2Var = uf5Var.P2) != null) {
            if (!ze2Var.u && !ze2Var.t && uf5Var.N1.M0() > uf5Var.E1.G - 5) {
                uf5Var.P2.l(false);
            }
            uf5Var.A1();
            uf5Var.b.invalidate();
        }
    }
}
