package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kc9 extends ug9 {
    public final nb6 a;
    public final qc9 b;

    public kc9(qc9 qc9Var, nb6 nb6Var) {
        this.b = qc9Var;
        this.a = nb6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        qc9 qc9Var = this.b;
        if (qc9Var.x && qc9Var.y && !qc9Var.w) {
            int M0 = this.a.M0();
            loadCount = qc9Var.getLoadCount();
            if (M0 >= (qc9Var.f.b() - 1) - loadCount) {
                qc9Var.c();
            }
        }
    }
}
