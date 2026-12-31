package defpackage;

import android.view.View;
public final class jp0 implements qk, eqa, u82, g54 {
    public final rp0 a;

    public jp0(rp0 rp0Var) {
        this.a = rp0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        rp0 rp0Var = this.a;
        rp0Var.g2 = i * 1000;
        rp0Var.b1(false, true);
    }

    @Override
    public final void m(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        rp0 rp0Var = this.a;
        int i3 = rp0Var.b2;
        int i4 = gp0.w;
        if (i3 == 2) {
            rp0Var.h2 = i;
        } else {
            rp0Var.i2 = i;
        }
        rp0Var.k2.a.c(rp0Var.W0(), true);
        if (rp0Var.b2 == 3) {
            rp0Var.b1(true, true);
        } else {
            rp0Var.b1(false, false);
        }
        eo0 eo0Var = rp0Var.a2;
        int W0 = rp0Var.W0();
        for (int i5 = 0; i5 < eo0Var.f.getChildCount(); i5++) {
            View childAt = eo0Var.f.getChildAt(i5);
            if (childAt instanceof whb) {
                xo xoVar = ((whb) childAt).r;
                if (W0 <= 0) {
                    G = "";
                } else {
                    G = rf6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                }
                xoVar.a();
                xoVar.c(G, true, true);
            }
            if (childAt instanceof v82) {
                v82 v82Var = (v82) childAt;
                int F = eo0Var.F(v82Var.getChat());
                boolean V = gd2.V(v82Var.x);
                if (v82Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = rf6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751313;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = rf6.M0(i2, null);
                    }
                    v82Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    v82Var.setSubtitle(rf6.G(W0, str, new Object[0]));
                }
            }
        }
        eo0Var.g(8);
        eo0Var.m(eo0Var.e.size() - 12, 12);
    }

    @Override
    public final void p() {
    }
}
