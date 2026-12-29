package defpackage;

import android.view.View;
public final class qp0 implements ok, wwa, ba2, e74 {
    public final yp0 a;

    public qp0(yp0 yp0Var) {
        this.a = yp0Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        yp0 yp0Var = this.a;
        yp0Var.g2 = i * 1000;
        yp0Var.b1(false, true);
    }

    @Override
    public final void m(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        yp0 yp0Var = this.a;
        int i3 = yp0Var.b2;
        int i4 = np0.w;
        if (i3 == 2) {
            yp0Var.h2 = i;
        } else {
            yp0Var.i2 = i;
        }
        yp0Var.k2.a.c(yp0Var.W0(), true);
        if (yp0Var.b2 == 3) {
            yp0Var.b1(true, true);
        } else {
            yp0Var.b1(false, false);
        }
        ko0 ko0Var = yp0Var.a2;
        int W0 = yp0Var.W0();
        for (int i5 = 0; i5 < ko0Var.f.getChildCount(); i5++) {
            View childAt = ko0Var.f.getChildAt(i5);
            if (childAt instanceof hpb) {
                vo voVar = ((hpb) childAt).r;
                if (W0 <= 0) {
                    G = "";
                } else {
                    G = fj6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                }
                voVar.a();
                voVar.c(G, true, true);
            }
            if (childAt instanceof ca2) {
                ca2 ca2Var = (ca2) childAt;
                int F = ko0Var.F(ca2Var.getChat());
                boolean V = qe2.V(ca2Var.x);
                if (ca2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = fj6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751313;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = fj6.M0(i2, null);
                    }
                    ca2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    ca2Var.setSubtitle(fj6.G(W0, str, new Object[0]));
                }
            }
        }
        ko0Var.g(8);
        ko0Var.m(ko0Var.e.size() - 12, 12);
    }

    @Override
    public final void o() {
    }
}
