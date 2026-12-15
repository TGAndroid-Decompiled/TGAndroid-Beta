package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pd5 extends vg9 {
    public final vf5 a;

    public pd5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vf5 vf5Var = this.a;
        vf5Var.b.invalidate();
        vf5Var.P3.invalidate();
    }
}
