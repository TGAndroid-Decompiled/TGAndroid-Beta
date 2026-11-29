package defpackage;

import android.widget.AbsListView;
public final class p96 implements AbsListView.OnScrollListener {
    public final q96 a;

    public p96(q96 q96Var) {
        this.a = q96Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        q96 q96Var = this.a;
        o96 o96Var = q96Var.H;
        nq nqVar = q96Var.P;
        if (i == 1 && nqVar.getInputMethodMode() != 2 && nqVar.getContentView() != null) {
            q96Var.L.removeCallbacks(o96Var);
            o96Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
