package defpackage;

import android.widget.AbsListView;
public final class fc6 implements AbsListView.OnScrollListener {
    public final gc6 a;

    public fc6(gc6 gc6Var) {
        this.a = gc6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        gc6 gc6Var = this.a;
        ec6 ec6Var = gc6Var.H;
        fq fqVar = gc6Var.P;
        if (i == 1 && fqVar.getInputMethodMode() != 2 && fqVar.getContentView() != null) {
            gc6Var.L.removeCallbacks(ec6Var);
            ec6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
