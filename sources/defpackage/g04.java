package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class g04 extends r65 {
    public final x24 Q;

    public g04(x24 x24Var) {
        super(5);
        this.Q = x24Var;
    }

    @Override
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        int n0 = super.n0(i, wh2Var, ka9Var);
        x24 x24Var = this.Q;
        if (n0 != 0 && x24Var.E0.getScrollState() == 1) {
            x24Var.Y1 = false;
            x24Var.Y();
        }
        if (x24Var.U0 == null) {
            q04 q04Var = new q04(x24Var, x24Var.d1, x24Var.u1.a(), x24Var.u1.f(), (byte) 0);
            x24Var.U0 = q04Var;
            q04Var.a();
        }
        x24Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        try {
            c66 c66Var = new c66(recyclerView.getContext(), 2);
            c66Var.a = i;
            v0(c66Var);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
