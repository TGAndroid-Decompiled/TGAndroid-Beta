package defpackage;

import android.widget.AbsListView;
public final class qe6 implements AbsListView.OnScrollListener {
    public final re6 a;

    public qe6(re6 re6Var) {
        this.a = re6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        re6 re6Var = this.a;
        pe6 pe6Var = re6Var.K;
        zq zqVar = re6Var.S;
        if (i == 1 && zqVar.getInputMethodMode() != 2 && zqVar.getContentView() != null) {
            re6Var.O.removeCallbacks(pe6Var);
            pe6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
