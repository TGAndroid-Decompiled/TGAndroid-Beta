package defpackage;

import android.content.Context;
public final class om7 extends m8a {
    public final byte L;
    public boolean M;
    public final lz0 N;

    public om7(lz0 lz0Var, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.L = b;
        this.N = lz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        lz0 lz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                rm7 rm7Var = (rm7) lz0Var;
                rm7Var.c2 = ol.M(64.0f) + getMeasuredHeight();
                rm7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = rm7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        mc9 mc9Var = rm7Var.j1;
                        x86 x86Var = new x86(rm7Var.getContext(), 2, 0.6f);
                        x86Var.a = 1;
                        x86Var.p = ol.M(36.0f);
                        mc9Var.getLayoutManager().v0(x86Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                thc thcVar = (thc) lz0Var;
                thcVar.g2 = ol.M(64.0f) + getMeasuredHeight();
                thcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = thcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        mc9 mc9Var2 = thcVar.j1;
                        x86 x86Var2 = new x86(thcVar.getContext(), 2, 0.6f);
                        x86Var2.a = 1;
                        x86Var2.p = ol.M(36.0f);
                        mc9Var2.getLayoutManager().v0(x86Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
