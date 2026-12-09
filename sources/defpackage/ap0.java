package defpackage;

import android.view.View;
public final class ap0 implements bk, jva, fa2, i64 {
    public final ip0 a;

    public ap0(ip0 ip0Var) {
        this.a = ip0Var;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        ip0 ip0Var = this.a;
        ip0Var.d2 = i * 1000;
        ip0Var.a1(false, true);
    }

    @Override
    public final void k(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        ip0 ip0Var = this.a;
        int i3 = ip0Var.Y1;
        int i4 = xo0.w;
        if (i3 == 2) {
            ip0Var.e2 = i;
        } else {
            ip0Var.f2 = i;
        }
        ip0Var.h2.a.c(ip0Var.V0(), true);
        if (ip0Var.Y1 == 3) {
            ip0Var.a1(true, true);
        } else {
            ip0Var.a1(false, false);
        }
        sn0 sn0Var = ip0Var.X1;
        int V0 = ip0Var.V0();
        for (int i5 = 0; i5 < sn0Var.f.getChildCount(); i5++) {
            View childAt = sn0Var.f.getChildAt(i5);
            if (childAt instanceof hnb) {
                io ioVar = ((hnb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = kh6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                ioVar.a();
                ioVar.c(G, true, true);
            }
            if (childAt instanceof ga2) {
                ga2 ga2Var = (ga2) childAt;
                int F = sn0Var.F(ga2Var.getChat());
                boolean V = we2.V(ga2Var.x);
                if (ga2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = kh6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751348;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = kh6.M0(i2, null);
                    }
                    ga2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    ga2Var.setSubtitle(kh6.G(V0, str, new Object[0]));
                }
            }
        }
        sn0Var.g(8);
        sn0Var.m(sn0Var.e.size() - 12, 12);
    }

    @Override
    public final void n() {
    }
}
