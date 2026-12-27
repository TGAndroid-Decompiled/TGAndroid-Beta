package defpackage;

import android.widget.AbsListView;
public final class rk6 implements AbsListView.OnScrollListener {
    public final sk6 a;

    public rk6(sk6 sk6Var) {
        this.a = sk6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        sk6 sk6Var = this.a;
        qk6 qk6Var = sk6Var.K;
        mr mrVar = sk6Var.S;
        if (i == 1 && mrVar.getInputMethodMode() != 2 && mrVar.getContentView() != null) {
            sk6Var.O.removeCallbacks(qk6Var);
            qk6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
