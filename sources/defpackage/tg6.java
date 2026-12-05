package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class tg6 extends ke9 {
    public final byte a;
    public final gh6 b;

    public tg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && gh6Var.u0 && gh6Var.v0) {
                    pl.v1(gh6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                gh6Var.N = z;
                if (!z && gh6Var.I != null) {
                    gh6Var.I = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                gh6 gh6Var = this.b;
                gh6Var.N0(false);
                if (gh6Var.I != null) {
                    gh6Var.K += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
