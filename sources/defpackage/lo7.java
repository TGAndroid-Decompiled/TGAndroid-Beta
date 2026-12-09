package defpackage;

import android.content.Context;
public final class lo7 extends zaa {
    public final byte L;
    public boolean M;
    public final wz0 N;

    public lo7(wz0 wz0Var, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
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
                po7 po7Var = (po7) wz0Var;
                po7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                po7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = po7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        hf9 hf9Var = po7Var.j1;
                        ta6 ta6Var = new ta6(po7Var.getContext(), 2, 0.6f);
                        ta6Var.a = 1;
                        ta6Var.p = bm.M(36.0f);
                        hf9Var.getLayoutManager().v0(ta6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ikc ikcVar = (ikc) wz0Var;
                ikcVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                ikcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = ikcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        hf9 hf9Var2 = ikcVar.j1;
                        ta6 ta6Var2 = new ta6(ikcVar.getContext(), 2, 0.6f);
                        ta6Var2.a = 1;
                        ta6Var2.p = bm.M(36.0f);
                        hf9Var2.getLayoutManager().v0(ta6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
