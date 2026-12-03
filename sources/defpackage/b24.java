package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class b24 extends n95 {
    public final s44 Q;

    public b24(s44 s44Var) {
        super(5);
        this.Q = s44Var;
    }

    @Override
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        int n0 = super.n0(i, ej2Var, md9Var);
        s44 s44Var = this.Q;
        if (n0 != 0 && s44Var.E0.getScrollState() == 1) {
            s44Var.Y1 = false;
            s44Var.Z();
        }
        if (s44Var.U0 == null) {
            l24 l24Var = new l24(s44Var, s44Var.d1, s44Var.u1.a(), s44Var.u1.f(), (byte) 0);
            s44Var.U0 = l24Var;
            l24Var.a();
        }
        s44Var.U0.b();
        return n0;
    }

    @Override
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        try {
            y86 y86Var = new y86(recyclerView.getContext(), 2);
            y86Var.a = i;
            v0(y86Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
