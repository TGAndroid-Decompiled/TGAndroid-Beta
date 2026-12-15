package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class az5 extends vg9 {
    public final ob6 a;
    public final mz5 b;

    public az5(mz5 mz5Var, ob6 ob6Var) {
        this.b = mz5Var;
        this.a = ob6Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mz5 mz5Var = this.b;
        mz5Var.D0();
        if (mz5Var.H1 && !mz5Var.G1) {
            if (mz5Var.I1 - this.a.M0() < 10) {
                mz5Var.z0();
            }
        }
    }
}
