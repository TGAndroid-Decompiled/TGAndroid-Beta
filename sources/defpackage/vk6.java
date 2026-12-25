package defpackage;

import android.widget.AbsListView;
public final class vk6 implements AbsListView.OnScrollListener {
    public final wk6 a;

    public vk6(wk6 wk6Var) {
        this.a = wk6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        wk6 wk6Var = this.a;
        uk6 uk6Var = wk6Var.K;
        or orVar = wk6Var.S;
        if (i == 1 && orVar.getInputMethodMode() != 2 && orVar.getContentView() != null) {
            wk6Var.O.removeCallbacks(uk6Var);
            uk6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
