package defpackage;

import android.widget.AbsListView;
public final class he6 implements AbsListView.OnScrollListener {
    public final ie6 a;

    public he6(ie6 ie6Var) {
        this.a = ie6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ie6 ie6Var = this.a;
        ge6 ge6Var = ie6Var.H;
        nq nqVar = ie6Var.P;
        if (i == 1 && nqVar.getInputMethodMode() != 2 && nqVar.getContentView() != null) {
            ie6Var.L.removeCallbacks(ge6Var);
            ge6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
