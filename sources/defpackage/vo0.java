package defpackage;

import android.view.View;
public final class vo0 implements vj, mua, ba2, e64 {
    public final dp0 a;

    public vo0(dp0 dp0Var) {
        this.a = dp0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        dp0 dp0Var = this.a;
        dp0Var.d2 = i * 1000;
        dp0Var.a1(false, true);
    }

    @Override
    public final void j(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        dp0 dp0Var = this.a;
        int i3 = dp0Var.Y1;
        int i4 = so0.w;
        if (i3 == 2) {
            dp0Var.e2 = i;
        } else {
            dp0Var.f2 = i;
        }
        dp0Var.h2.a.c(dp0Var.V0(), true);
        if (dp0Var.Y1 == 3) {
            dp0Var.a1(true, true);
        } else {
            dp0Var.a1(false, false);
        }
        nn0 nn0Var = dp0Var.X1;
        int V0 = dp0Var.V0();
        for (int i5 = 0; i5 < nn0Var.f.getChildCount(); i5++) {
            View childAt = nn0Var.f.getChildAt(i5);
            if (childAt instanceof lmb) {
                ao aoVar = ((lmb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = fg6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                aoVar.a();
                aoVar.c(G, true, true);
            }
            if (childAt instanceof ca2) {
                ca2 ca2Var = (ca2) childAt;
                int F = nn0Var.F(ca2Var.getChat());
                boolean V = se2.V(ca2Var.x);
                if (ca2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = fg6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751348;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = fg6.M0(i2, null);
                    }
                    ca2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    ca2Var.setSubtitle(fg6.G(V0, str, new Object[0]));
                }
            }
        }
        nn0Var.g(8);
        nn0Var.m(nn0Var.e.size() - 12, 12);
    }

    @Override
    public final void n() {
    }
}
