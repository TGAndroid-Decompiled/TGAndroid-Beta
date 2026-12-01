package defpackage;

import android.view.View;
public final class do0 implements gj, yra, j92, e54 {
    public final lo0 a;

    public do0(lo0 lo0Var) {
        this.a = lo0Var;
    }

    @Override
    public final void l(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        lo0 lo0Var = this.a;
        int i3 = lo0Var.Y1;
        int i4 = ao0.w;
        if (i3 == 2) {
            lo0Var.e2 = i;
        } else {
            lo0Var.f2 = i;
        }
        lo0Var.h2.a.c(lo0Var.V0(), true);
        if (lo0Var.Y1 == 3) {
            lo0Var.a1(true, true);
        } else {
            lo0Var.a1(false, false);
        }
        vm0 vm0Var = lo0Var.X1;
        int V0 = lo0Var.V0();
        for (int i5 = 0; i5 < vm0Var.f.getChildCount(); i5++) {
            View childAt = vm0Var.f.getChildAt(i5);
            if (childAt instanceof xjb) {
                hn hnVar = ((xjb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = ue6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                hnVar.a();
                hnVar.c(G, true, true);
            }
            if (childAt instanceof k92) {
                k92 k92Var = (k92) childAt;
                int F = vm0Var.F(k92Var.getChat());
                boolean V = ae2.V(k92Var.x);
                if (k92Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = ue6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751347;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = ue6.M0(i2, null);
                    }
                    k92Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    k92Var.setSubtitle(ue6.G(V0, str, new Object[0]));
                }
            }
        }
        vm0Var.g(8);
        vm0Var.l(vm0Var.e.size() - 12, 12);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        lo0 lo0Var = this.a;
        lo0Var.d2 = i * 1000;
        lo0Var.a1(false, true);
    }

    @Override
    public final void n() {
    }
}
