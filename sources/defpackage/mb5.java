package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class mb5 extends ue9 {
    public final td5 a;

    public mb5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        td5 td5Var = this.a;
        td5Var.b.invalidate();
        td5Var.P3.invalidate();
    }
}
