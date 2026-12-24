package defpackage;

import android.view.View;
public final class el1 implements View.OnClickListener {
    public final byte a;
    public final ll1 b;

    public el1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        ll1 ll1Var = this.b;
        switch (b) {
            case 0:
                ll1Var.m0(view);
                return;
            case 1:
                m06 m06Var = ll1Var.w;
                if (ll1Var.y != null) {
                    z = true;
                } else {
                    z = false;
                }
                m06Var.n(z, new bl1(ll1Var, (byte) 1), new n1(ll1Var, (byte) 11), 0);
                ll1Var.N.I(0);
                ll1Var.N.L(43);
                ll1Var.h.d();
                return;
            case 2:
                if (!ll1Var.n0) {
                    ll1Var.r0();
                    return;
                } else if (ll1Var.e0) {
                    ll1Var.e0 = false;
                    ll1Var.t0();
                    return;
                } else {
                    return;
                }
            default:
                if (!ll1Var.e0) {
                    ll1Var.e0 = true;
                    ll1Var.t0();
                    return;
                }
                return;
        }
    }
}
