package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class od5 extends ug9 {
    public final uf5 a;

    public od5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uf5 uf5Var = this.a;
        uf5Var.b.invalidate();
        uf5Var.P3.invalidate();
    }
}
