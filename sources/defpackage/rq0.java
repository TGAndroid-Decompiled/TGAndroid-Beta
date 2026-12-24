package defpackage;

import android.view.View;
public final class rq0 implements cl, k6b, kc2, za4 {
    public final zq0 a;

    public rq0(zq0 zq0Var) {
        this.a = zq0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        zq0 zq0Var = this.a;
        zq0Var.g2 = i * 1000;
        zq0Var.b1(false, true);
    }

    @Override
    public final void j(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        zq0 zq0Var = this.a;
        int i3 = zq0Var.b2;
        int i4 = oq0.w;
        if (i3 == 2) {
            zq0Var.h2 = i;
        } else {
            zq0Var.i2 = i;
        }
        zq0Var.k2.a.c(zq0Var.W0(), true);
        if (zq0Var.b2 == 3) {
            zq0Var.b1(true, true);
        } else {
            zq0Var.b1(false, false);
        }
        kp0 kp0Var = zq0Var.a2;
        int W0 = zq0Var.W0();
        for (int i5 = 0; i5 < kp0Var.f.getChildCount(); i5++) {
            View childAt = kp0Var.f.getChildAt(i5);
            if (childAt instanceof czb) {
                kp kpVar = ((czb) childAt).r;
                if (W0 <= 0) {
                    G = "";
                } else {
                    G = xo6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                }
                kpVar.a();
                kpVar.c(G, true, true);
            }
            if (childAt instanceof lc2) {
                lc2 lc2Var = (lc2) childAt;
                int F = kp0Var.F(lc2Var.getChat());
                boolean V = hh2.V(lc2Var.x);
                if (lc2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = xo6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751313;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = xo6.M0(i2, null);
                    }
                    lc2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    lc2Var.setSubtitle(xo6.G(W0, str, new Object[0]));
                }
            }
        }
        kp0Var.g(8);
        kp0Var.m(kp0Var.e.size() - 12, 12);
    }

    @Override
    public final void o() {
    }
}
