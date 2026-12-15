package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class md5 extends rg9 {
    public final sf5 a;

    public md5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        sf5 sf5Var = this.a;
        sf5Var.b.invalidate();
        sf5Var.P3.invalidate();
    }
}
