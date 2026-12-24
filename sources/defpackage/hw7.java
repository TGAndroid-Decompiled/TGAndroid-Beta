package defpackage;

import android.content.Context;
public final class hw7 extends ola {
    public final byte O;
    public boolean P;
    public final k11 Q;

    public hw7(k11 k11Var, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.O = b;
        this.Q = k11Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        k11 k11Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                kw7 kw7Var = (kw7) k11Var;
                kw7Var.f2 = cn.M(64.0f) + getMeasuredHeight();
                kw7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = kw7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        uo9 uo9Var = kw7Var.m1;
                        fi6 fi6Var = new fi6(kw7Var.getContext(), 2, 0.6f);
                        fi6Var.a = 1;
                        fi6Var.p = cn.M(36.0f);
                        uo9Var.getLayoutManager().v0(fi6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                bxc bxcVar = (bxc) k11Var;
                bxcVar.j2 = cn.M(64.0f) + getMeasuredHeight();
                bxcVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = bxcVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        uo9 uo9Var2 = bxcVar.m1;
                        fi6 fi6Var2 = new fi6(bxcVar.getContext(), 2, 0.6f);
                        fi6Var2.a = 1;
                        fi6Var2.p = cn.M(36.0f);
                        uo9Var2.getLayoutManager().v0(fi6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
