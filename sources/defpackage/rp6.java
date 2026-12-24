package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class rp6 extends lp9 {
    public final byte a;
    public final eq6 b;

    public rp6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && eq6Var.x0 && eq6Var.y0) {
                    cn.x1(eq6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                eq6Var.Q = z;
                if (!z && eq6Var.L != null) {
                    eq6Var.L = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                eq6 eq6Var = this.b;
                eq6Var.V0(false);
                if (eq6Var.L != null) {
                    eq6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
