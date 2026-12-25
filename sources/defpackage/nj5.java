package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nj5 extends lo9 {
    public final ul5 a;

    public nj5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ul5 ul5Var = this.a;
        ul5Var.b.invalidate();
        ul5Var.S3.invalidate();
    }
}
