package defpackage;

import android.widget.AbsListView;
public final class ac6 implements AbsListView.OnScrollListener {
    public final bc6 a;

    public ac6(bc6 bc6Var) {
        this.a = bc6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        bc6 bc6Var = this.a;
        zb6 zb6Var = bc6Var.H;
        aq aqVar = bc6Var.P;
        if (i == 1 && aqVar.getInputMethodMode() != 2 && aqVar.getContentView() != null) {
            bc6Var.L.removeCallbacks(zb6Var);
            zb6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
