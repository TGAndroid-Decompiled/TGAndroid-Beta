package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class f95 extends kb9 {
    public final lb5 a;

    public f95(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lb5 lb5Var = this.a;
        lb5Var.b.invalidate();
        lb5Var.T3.invalidate();
    }
}
