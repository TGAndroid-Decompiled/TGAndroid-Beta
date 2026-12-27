package defpackage;

import android.view.View;
public final class nq0 implements bl, d6b, cc2, ta4 {
    public final vq0 a;

    public nq0(vq0 vq0Var) {
        this.a = vq0Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        vq0 vq0Var = this.a;
        vq0Var.g2 = i * 1000;
        vq0Var.b1(false, true);
    }

    @Override
    public final void m(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        vq0 vq0Var = this.a;
        int i3 = vq0Var.b2;
        int i4 = kq0.w;
        if (i3 == 2) {
            vq0Var.h2 = i;
        } else {
            vq0Var.i2 = i;
        }
        vq0Var.k2.a.c(vq0Var.W0(), true);
        if (vq0Var.b2 == 3) {
            vq0Var.b1(true, true);
        } else {
            vq0Var.b1(false, false);
        }
        gp0 gp0Var = vq0Var.a2;
        int W0 = vq0Var.W0();
        for (int i5 = 0; i5 < gp0Var.f.getChildCount(); i5++) {
            View childAt = gp0Var.f.getChildAt(i5);
            if (childAt instanceof wyb) {
                ip ipVar = ((wyb) childAt).r;
                if (W0 <= 0) {
                    G = "";
                } else {
                    G = qo6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                }
                ipVar.a();
                ipVar.c(G, true, true);
            }
            if (childAt instanceof dc2) {
                dc2 dc2Var = (dc2) childAt;
                int F = gp0Var.F(dc2Var.getChat());
                boolean V = yg2.V(dc2Var.x);
                if (dc2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = qo6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751313;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = qo6.M0(i2, null);
                    }
                    dc2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    dc2Var.setSubtitle(qo6.G(W0, str, new Object[0]));
                }
            }
        }
        gp0Var.g(8);
        gp0Var.m(gp0Var.e.size() - 12, 12);
    }

    @Override
    public final void p() {
    }
}
