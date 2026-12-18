package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ki5 extends sn9 {
    public final rk5 a;

    public ki5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rk5 rk5Var = this.a;
        rk5Var.b.invalidate();
        rk5Var.S3.invalidate();
    }
}
