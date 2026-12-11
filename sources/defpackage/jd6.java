package defpackage;

import android.widget.AbsListView;
public final class jd6 implements AbsListView.OnScrollListener {
    public final kd6 a;

    public jd6(kd6 kd6Var) {
        this.a = kd6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        kd6 kd6Var = this.a;
        id6 id6Var = kd6Var.H;
        mq mqVar = kd6Var.P;
        if (i == 1 && mqVar.getInputMethodMode() != 2 && mqVar.getContentView() != null) {
            kd6Var.L.removeCallbacks(id6Var);
            id6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
