package defpackage;

import android.view.View;
public final class po0 implements oj, rsa, w92, z54 {
    public final xo0 a;

    public po0(xo0 xo0Var) {
        this.a = xo0Var;
    }

    @Override
    public final void k(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        xo0 xo0Var = this.a;
        int i3 = xo0Var.Y1;
        int i4 = mo0.w;
        if (i3 == 2) {
            xo0Var.e2 = i;
        } else {
            xo0Var.f2 = i;
        }
        xo0Var.h2.a.c(xo0Var.V0(), true);
        if (xo0Var.Y1 == 3) {
            xo0Var.a1(true, true);
        } else {
            xo0Var.a1(false, false);
        }
        hn0 hn0Var = xo0Var.X1;
        int V0 = xo0Var.V0();
        for (int i5 = 0; i5 < hn0Var.f.getChildCount(); i5++) {
            View childAt = hn0Var.f.getChildAt(i5);
            if (childAt instanceof qkb) {
                un unVar = ((qkb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = pf6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                unVar.a();
                unVar.c(G, true, true);
            }
            if (childAt instanceof x92) {
                x92 x92Var = (x92) childAt;
                int F = hn0Var.F(x92Var.getChat());
                boolean V = ne2.V(x92Var.x);
                if (x92Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = pf6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751347;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = pf6.M0(i2, null);
                    }
                    x92Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    x92Var.setSubtitle(pf6.G(V0, str, new Object[0]));
                }
            }
        }
        hn0Var.g(8);
        hn0Var.m(hn0Var.e.size() - 12, 12);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        xo0 xo0Var = this.a;
        xo0Var.d2 = i * 1000;
        xo0Var.a1(false, true);
    }

    @Override
    public final void p() {
    }
}
