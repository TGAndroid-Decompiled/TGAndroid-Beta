package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class io6 extends sn9 {
    public final byte a;
    public final vo6 b;

    public io6(vo6 vo6Var, byte b) {
        this.a = b;
        this.b = vo6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        vo6 vo6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && vo6Var.x0 && vo6Var.y0) {
                    cm.w1(vo6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                vo6Var.Q = z;
                if (!z && vo6Var.L != null) {
                    vo6Var.L = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                vo6 vo6Var = this.b;
                vo6Var.V0(false);
                if (vo6Var.L != null) {
                    vo6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
