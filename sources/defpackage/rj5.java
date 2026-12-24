package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rj5 extends lp9 {
    public final yl5 a;

    public rj5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yl5 yl5Var = this.a;
        yl5Var.b.invalidate();
        yl5Var.S3.invalidate();
    }
}
