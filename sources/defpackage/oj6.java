package defpackage;

import android.widget.AbsListView;
public final class oj6 implements AbsListView.OnScrollListener {
    public final pj6 a;

    public oj6(pj6 pj6Var) {
        this.a = pj6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        pj6 pj6Var = this.a;
        nj6 nj6Var = pj6Var.K;
        oq oqVar = pj6Var.S;
        if (i == 1 && oqVar.getInputMethodMode() != 2 && oqVar.getContentView() != null) {
            pj6Var.O.removeCallbacks(nj6Var);
            nj6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
