package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class da5 extends oc9 {
    public final jc5 a;

    public da5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jc5 jc5Var = this.a;
        jc5Var.b.invalidate();
        jc5Var.P3.invalidate();
    }
}
