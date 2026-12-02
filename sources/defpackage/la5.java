package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class la5 extends fd9 {
    public final ed5 a;

    public la5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.a.b.invalidate();
    }
}
