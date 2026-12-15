package defpackage;

import android.content.Context;
public final class ap7 extends cca {
    public final byte L;
    public boolean M;
    public final wz0 N;

    public ap7(wz0 wz0Var, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.L = b;
        this.N = wz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        wz0 wz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ep7 ep7Var = (ep7) wz0Var;
                ep7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                ep7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = ep7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        gg9 gg9Var = ep7Var.j1;
                        sb6 sb6Var = new sb6(ep7Var.getContext(), 2, 0.6f);
                        sb6Var.a = 1;
                        sb6Var.p = bm.M(36.0f);
                        gg9Var.getLayoutManager().v0(sb6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                dmc dmcVar = (dmc) wz0Var;
                dmcVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                dmcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = dmcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        gg9 gg9Var2 = dmcVar.j1;
                        sb6 sb6Var2 = new sb6(dmcVar.getContext(), 2, 0.6f);
                        sb6Var2.a = 1;
                        sb6Var2.p = bm.M(36.0f);
                        gg9Var2.getLayoutManager().v0(sb6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
