package defpackage;

import android.widget.AbsListView;
public final class ob6 implements AbsListView.OnScrollListener {
    public final pb6 a;

    public ob6(pb6 pb6Var) {
        this.a = pb6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        pb6 pb6Var = this.a;
        nb6 nb6Var = pb6Var.H;
        zp zpVar = pb6Var.P;
        if (i == 1 && zpVar.getInputMethodMode() != 2 && zpVar.getContentView() != null) {
            pb6Var.L.removeCallbacks(nb6Var);
            nb6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
