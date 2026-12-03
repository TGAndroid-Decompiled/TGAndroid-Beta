package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class jw5 extends ed9 {
    public final u86 a;
    public final ww5 b;

    public jw5(ww5 ww5Var, u86 u86Var) {
        this.b = ww5Var;
        this.a = u86Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ww5 ww5Var = this.b;
        ww5Var.D0();
        if (ww5Var.H1 && !ww5Var.G1) {
            if (ww5Var.I1 - this.a.M0() < 10) {
                ww5Var.z0();
            }
        }
    }
}
