package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ej6 extends ag9 {
    public final byte a;
    public final qj6 b;

    public ej6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && qj6Var.x0 && qj6Var.y0) {
                    nm.x1(qj6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                qj6Var.Q = z;
                if (!z && qj6Var.L != null) {
                    qj6Var.L = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                qj6 qj6Var = this.b;
                qj6Var.V0(false);
                if (qj6Var.L != null) {
                    qj6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
