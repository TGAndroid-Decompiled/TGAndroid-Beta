package defpackage;

import android.widget.AbsListView;
public final class cb6 implements AbsListView.OnScrollListener {
    public final db6 a;

    public cb6(db6 db6Var) {
        this.a = db6Var;
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        db6 db6Var = this.a;
        bb6 bb6Var = db6Var.K;
        br brVar = db6Var.S;
        if (i == 1 && brVar.getInputMethodMode() != 2 && brVar.getContentView() != null) {
            db6Var.O.removeCallbacks(bb6Var);
            bb6Var.run();
        }
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
