package defpackage;

import android.view.View;
public final class qo0 implements pj, rsa, x92, a64 {
    public final yo0 a;

    public qo0(yo0 yo0Var) {
        this.a = yo0Var;
    }

    @Override
    public final void k(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        yo0 yo0Var = this.a;
        int i3 = yo0Var.Y1;
        int i4 = no0.w;
        if (i3 == 2) {
            yo0Var.e2 = i;
        } else {
            yo0Var.f2 = i;
        }
        yo0Var.h2.a.c(yo0Var.V0(), true);
        if (yo0Var.Y1 == 3) {
            yo0Var.a1(true, true);
        } else {
            yo0Var.a1(false, false);
        }
        in0 in0Var = yo0Var.X1;
        int V0 = yo0Var.V0();
        for (int i5 = 0; i5 < in0Var.f.getChildCount(); i5++) {
            View childAt = in0Var.f.getChildAt(i5);
            if (childAt instanceof qkb) {
                vn vnVar = ((qkb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = qf6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                vnVar.a();
                vnVar.c(G, true, true);
            }
            if (childAt instanceof y92) {
                y92 y92Var = (y92) childAt;
                int F = in0Var.F(y92Var.getChat());
                boolean V = oe2.V(y92Var.x);
                if (y92Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = qf6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751347;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = qf6.M0(i2, null);
                    }
                    y92Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    y92Var.setSubtitle(qf6.G(V0, str, new Object[0]));
                }
            }
        }
        in0Var.g(8);
        in0Var.m(in0Var.e.size() - 12, 12);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        yo0 yo0Var = this.a;
        yo0Var.d2 = i * 1000;
        yo0Var.a1(false, true);
    }

    @Override
    public final void p() {
    }
}
