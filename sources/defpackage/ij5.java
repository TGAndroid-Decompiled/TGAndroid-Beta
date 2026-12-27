package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ij5 extends fp9 {
    public final pl5 a;

    public ij5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pl5 pl5Var = this.a;
        pl5Var.b.invalidate();
        pl5Var.S3.invalidate();
    }
}
