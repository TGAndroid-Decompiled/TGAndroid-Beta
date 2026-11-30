package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class b85 extends da9 {
    public final ha5 a;

    public b85(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ha5 ha5Var = this.a;
        ha5Var.b.invalidate();
        ha5Var.T3.invalidate();
    }
}
