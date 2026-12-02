package defpackage;

import android.widget.AbsListView;
public final class pb6 implements AbsListView.OnScrollListener {
    public final qb6 a;

    public pb6(qb6 qb6Var) {
        this.a = qb6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        qb6 qb6Var = this.a;
        ob6 ob6Var = qb6Var.H;
        zp zpVar = qb6Var.P;
        if (i == 1 && zpVar.getInputMethodMode() != 2 && zpVar.getContentView() != null) {
            qb6Var.L.removeCallbacks(ob6Var);
            ob6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
