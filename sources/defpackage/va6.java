package defpackage;

import android.widget.AbsListView;
public final class va6 implements AbsListView.OnScrollListener {
    public final wa6 a;

    public va6(wa6 wa6Var) {
        this.a = wa6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        wa6 wa6Var = this.a;
        ua6 ua6Var = wa6Var.H;
        mp mpVar = wa6Var.P;
        if (i == 1 && mpVar.getInputMethodMode() != 2 && mpVar.getContentView() != null) {
            wa6Var.L.removeCallbacks(ua6Var);
            ua6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
