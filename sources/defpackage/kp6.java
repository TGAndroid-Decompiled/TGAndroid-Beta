package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kp6 extends fp9 {
    public final byte a;
    public final xp6 b;

    public kp6(xp6 xp6Var, byte b) {
        this.a = b;
        this.b = xp6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        xp6 xp6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && xp6Var.x0 && xp6Var.y0) {
                    an.x1(xp6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                xp6Var.Q = z;
                if (!z && xp6Var.L != null) {
                    xp6Var.L = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                xp6 xp6Var = this.b;
                xp6Var.V0(false);
                if (xp6Var.L != null) {
                    xp6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
