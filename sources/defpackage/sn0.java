package defpackage;

import android.view.View;
public final class sn0 implements gj, lpa, o82, g44 {
    public final ao0 a;

    public sn0(ao0 ao0Var) {
        this.a = ao0Var;
    }

    @Override
    public final void l(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        ao0 ao0Var = this.a;
        int i3 = ao0Var.c2;
        int i4 = pn0.w;
        if (i3 == 2) {
            ao0Var.i2 = i;
        } else {
            ao0Var.j2 = i;
        }
        ao0Var.l2.a.c(ao0Var.b1(), true);
        if (ao0Var.c2 == 3) {
            ao0Var.g1(true, true);
        } else {
            ao0Var.g1(false, false);
        }
        km0 km0Var = ao0Var.b2;
        int b1 = ao0Var.b1();
        for (int i5 = 0; i5 < km0Var.f.getChildCount(); i5++) {
            View childAt = km0Var.f.getChildAt(i5);
            if (childAt instanceof khb) {
                hn hnVar = ((khb) childAt).r;
                if (b1 <= 0) {
                    G = "";
                } else {
                    G = sc6.G(b1, "BoostingBoostsCountTitle", Integer.valueOf(b1));
                }
                hnVar.a();
                hnVar.c(G, true, true);
            }
            if (childAt instanceof p82) {
                p82 p82Var = (p82) childAt;
                int F = km0Var.F(p82Var.getChat());
                boolean V = fd2.V(p82Var.x);
                if (p82Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = sc6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751347;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = sc6.M0(i2, null);
                    }
                    p82Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    p82Var.setSubtitle(sc6.G(b1, str, new Object[0]));
                }
            }
        }
        km0Var.g(8);
        km0Var.l(km0Var.e.size() - 12, 12);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ao0 ao0Var = this.a;
        ao0Var.h2 = i * 1000;
        ao0Var.g1(false, true);
    }

    @Override
    public final void n() {
    }
}
