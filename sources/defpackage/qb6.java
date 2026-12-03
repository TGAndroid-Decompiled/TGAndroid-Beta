package defpackage;

import android.widget.AbsListView;
public final class qb6 implements AbsListView.OnScrollListener {
    public final rb6 a;

    public qb6(rb6 rb6Var) {
        this.a = rb6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        rb6 rb6Var = this.a;
        pb6 pb6Var = rb6Var.H;
        aq aqVar = rb6Var.P;
        if (i == 1 && aqVar.getInputMethodMode() != 2 && aqVar.getContentView() != null) {
            rb6Var.L.removeCallbacks(pb6Var);
            pb6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
