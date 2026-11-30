package defpackage;

import android.widget.AbsListView;
public final class u86 implements AbsListView.OnScrollListener {
    public final v86 a;

    public u86(v86 v86Var) {
        this.a = v86Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        v86 v86Var = this.a;
        t86 t86Var = v86Var.H;
        np npVar = v86Var.P;
        if (i == 1 && npVar.getInputMethodMode() != 2 && npVar.getContentView() != null) {
            v86Var.L.removeCallbacks(t86Var);
            t86Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
