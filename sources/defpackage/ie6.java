package defpackage;

import android.widget.AbsListView;
public final class ie6 implements AbsListView.OnScrollListener {
    public final je6 a;

    public ie6(je6 je6Var) {
        this.a = je6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        je6 je6Var = this.a;
        he6 he6Var = je6Var.H;
        nq nqVar = je6Var.P;
        if (i == 1 && nqVar.getInputMethodMode() != 2 && nqVar.getContentView() != null) {
            je6Var.L.removeCallbacks(he6Var);
            he6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
