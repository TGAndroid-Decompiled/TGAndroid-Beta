package defpackage;

import android.widget.AbsListView;
public final class me6 implements AbsListView.OnScrollListener {
    public final ne6 a;

    public me6(ne6 ne6Var) {
        this.a = ne6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ne6 ne6Var = this.a;
        le6 le6Var = ne6Var.K;
        zq zqVar = ne6Var.S;
        if (i == 1 && zqVar.getInputMethodMode() != 2 && zqVar.getContentView() != null) {
            ne6Var.O.removeCallbacks(le6Var);
            le6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
