package defpackage;

import android.widget.AbsListView;
public final class kd6 implements AbsListView.OnScrollListener {
    public final ld6 a;

    public kd6(ld6 ld6Var) {
        this.a = ld6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ld6 ld6Var = this.a;
        jd6 jd6Var = ld6Var.H;
        mq mqVar = ld6Var.P;
        if (i == 1 && mqVar.getInputMethodMode() != 2 && mqVar.getContentView() != null) {
            ld6Var.L.removeCallbacks(jd6Var);
            jd6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
