package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class op6 extends lo9 {
    public final byte a;
    public final bq6 b;

    public op6(bq6 bq6Var, byte b) {
        this.a = b;
        this.b = bq6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        bq6 bq6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && bq6Var.x0 && bq6Var.y0) {
                    cn.x1(bq6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                bq6Var.Q = z;
                if (!z && bq6Var.L != null) {
                    bq6Var.L = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                bq6 bq6Var = this.b;
                bq6Var.V0(false);
                if (bq6Var.L != null) {
                    bq6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
