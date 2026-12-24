package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class be5 extends si9 {
    public final jg5 a;

    public be5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jg5 jg5Var = this.a;
        jg5Var.b.invalidate();
        jg5Var.P3.invalidate();
    }
}
