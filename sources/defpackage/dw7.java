package defpackage;

import android.content.Context;
public final class dw7 extends gla {
    public final byte O;
    public boolean P;
    public final e11 Q;

    public dw7(e11 e11Var, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.O = b;
        this.Q = e11Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        e11 e11Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                gw7 gw7Var = (gw7) e11Var;
                gw7Var.f2 = an.M(64.0f) + getMeasuredHeight();
                gw7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = gw7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        oo9 oo9Var = gw7Var.m1;
                        zh6 zh6Var = new zh6(gw7Var.getContext(), 2, 0.6f);
                        zh6Var.a = 1;
                        zh6Var.p = an.M(36.0f);
                        oo9Var.getLayoutManager().v0(zh6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                gge ggeVar = (gge) e11Var;
                ggeVar.j2 = an.M(64.0f) + getMeasuredHeight();
                ggeVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = ggeVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        oo9 oo9Var2 = ggeVar.m1;
                        zh6 zh6Var2 = new zh6(ggeVar.getContext(), 2, 0.6f);
                        zh6Var2.a = 1;
                        zh6Var2.p = an.M(36.0f);
                        oo9Var2.getLayoutManager().v0(zh6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
