package defpackage;

import android.content.Context;
public final class rk7 extends t5a {
    public final byte L;
    public boolean M;
    public final nz0 N;

    public rk7(nz0 nz0Var, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.L = b;
        this.N = nz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        nz0 nz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                uk7 uk7Var = (uk7) nz0Var;
                uk7Var.g2 = hm.L(64.0f) + getMeasuredHeight();
                uk7Var.f2.G();
                boolean z2 = this.M;
                boolean z3 = uk7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        u99 u99Var = uk7Var.n1;
                        x66 x66Var = new x66(uk7Var.getContext(), 2, 0.6f);
                        x66Var.a = 1;
                        x66Var.p = hm.L(36.0f);
                        u99Var.getLayoutManager().v0(x66Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                uec uecVar = (uec) nz0Var;
                uecVar.k2 = hm.L(64.0f) + getMeasuredHeight();
                uecVar.j2.G();
                boolean z4 = this.M;
                boolean z5 = uecVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        u99 u99Var2 = uecVar.n1;
                        x66 x66Var2 = new x66(uecVar.getContext(), 2, 0.6f);
                        x66Var2.a = 1;
                        x66Var2.p = hm.L(36.0f);
                        u99Var2.getLayoutManager().v0(x66Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
