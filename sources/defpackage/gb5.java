package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gb5 extends ke9 {
    public final nd5 a;

    public gb5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nd5 nd5Var = this.a;
        nd5Var.b.invalidate();
        nd5Var.P3.invalidate();
    }
}
