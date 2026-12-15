package defpackage;

import android.widget.AbsListView;
public final class fe6 implements AbsListView.OnScrollListener {
    public final ge6 a;

    public fe6(ge6 ge6Var) {
        this.a = ge6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ge6 ge6Var = this.a;
        ee6 ee6Var = ge6Var.H;
        nq nqVar = ge6Var.P;
        if (i == 1 && nqVar.getInputMethodMode() != 2 && nqVar.getContentView() != null) {
            ge6Var.L.removeCallbacks(ee6Var);
            ee6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
