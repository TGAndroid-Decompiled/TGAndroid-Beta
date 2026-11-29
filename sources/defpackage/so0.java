package defpackage;

import android.view.View;
public final class so0 implements hk, tpa, l92, c54 {
    public final ap0 a;

    public so0(ap0 ap0Var) {
        this.a = ap0Var;
    }

    @Override
    public final void l(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        ap0 ap0Var = this.a;
        int i3 = ap0Var.c2;
        int i4 = po0.w;
        if (i3 == 2) {
            ap0Var.i2 = i;
        } else {
            ap0Var.j2 = i;
        }
        ap0Var.l2.a.c(ap0Var.b1(), true);
        if (ap0Var.c2 == 3) {
            ap0Var.g1(true, true);
        } else {
            ap0Var.g1(false, false);
        }
        kn0 kn0Var = ap0Var.b2;
        int b1 = ap0Var.b1();
        for (int i5 = 0; i5 < kn0Var.f.getChildCount(); i5++) {
            View childAt = kn0Var.f.getChildAt(i5);
            if (childAt instanceof uhb) {
                jo joVar = ((uhb) childAt).r;
                if (b1 <= 0) {
                    G = "";
                } else {
                    G = nd6.G(b1, "BoostingBoostsCountTitle", Integer.valueOf(b1));
                }
                joVar.a();
                joVar.c(G, true, true);
            }
            if (childAt instanceof m92) {
                m92 m92Var = (m92) childAt;
                int F = kn0Var.F(m92Var.getChat());
                boolean V = de2.V(m92Var.x);
                if (m92Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = nd6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751323;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = nd6.M0(i2, null);
                    }
                    m92Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    m92Var.setSubtitle(nd6.G(b1, str, new Object[0]));
                }
            }
        }
        kn0Var.g(8);
        kn0Var.l(kn0Var.e.size() - 12, 12);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ap0 ap0Var = this.a;
        ap0Var.h2 = i * 1000;
        ap0Var.g1(false, true);
    }

    @Override
    public final void n() {
    }
}
