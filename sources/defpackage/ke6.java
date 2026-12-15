package defpackage;

import android.widget.AbsListView;
public final class ke6 implements AbsListView.OnScrollListener {
    public final le6 a;

    public ke6(le6 le6Var) {
        this.a = le6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        le6 le6Var = this.a;
        je6 je6Var = le6Var.H;
        nq nqVar = le6Var.P;
        if (i == 1 && nqVar.getInputMethodMode() != 2 && nqVar.getContentView() != null) {
            le6Var.L.removeCallbacks(je6Var);
            je6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
