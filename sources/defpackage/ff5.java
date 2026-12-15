package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class ff5 extends vg9 {
    public final vf5 a;

    public ff5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        of9 of9Var;
        vf5 vf5Var = this.a;
        ef5 ef5Var = vf5Var.F1;
        if (i == 0) {
            int M = bm.M(74.0f);
            ef5Var.getChildAt(0);
            if ((vf5Var.o2 - M) + vf5Var.r0 < a.getCurrentActionBarHeight() && ef5Var.canScrollVertically(1) && (of9Var = (of9) ef5Var.M(0)) != null) {
                View view = of9Var.a;
                if (view.getTop() > 0) {
                    ef5Var.B0(0, view.getTop(), null);
                    return;
                }
                return;
            }
            return;
        }
        wm5 wm5Var = vf5Var.b2;
        if (wm5Var != null) {
            wm5Var.a();
        }
        wm5 wm5Var2 = vf5Var.c2;
        if (wm5Var2 != null) {
            wm5Var2.a();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ze2 ze2Var;
        vf5 vf5Var = this.a;
        if (vf5Var.F1.getChildCount() > 0 && (ze2Var = vf5Var.P2) != null) {
            if (!ze2Var.u && !ze2Var.t && vf5Var.N1.M0() > vf5Var.E1.G - 5) {
                vf5Var.P2.l(false);
            }
            vf5Var.A1();
            vf5Var.b.invalidate();
        }
    }
}
