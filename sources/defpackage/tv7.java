package defpackage;

import android.content.Context;
public final class tv7 extends nka {
    public final byte O;
    public boolean P;
    public final j11 Q;

    public tv7(j11 j11Var, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.O = b;
        this.Q = j11Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        j11 j11Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                wv7 wv7Var = (wv7) j11Var;
                wv7Var.f2 = cn.M(64.0f) + getMeasuredHeight();
                wv7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = wv7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        un9 un9Var = wv7Var.m1;
                        di6 di6Var = new di6(wv7Var.getContext(), 2, 0.6f);
                        di6Var.a = 1;
                        di6Var.p = cn.M(36.0f);
                        un9Var.getLayoutManager().v0(di6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                svc svcVar = (svc) j11Var;
                svcVar.j2 = cn.M(64.0f) + getMeasuredHeight();
                svcVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = svcVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        un9 un9Var2 = svcVar.m1;
                        di6 di6Var2 = new di6(svcVar.getContext(), 2, 0.6f);
                        di6Var2.a = 1;
                        di6Var2.p = cn.M(36.0f);
                        un9Var2.getLayoutManager().v0(di6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
