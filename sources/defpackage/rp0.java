package defpackage;

import android.view.View;
public final class rp0 implements ck, n4b, jb2, s94 {
    public final zp0 a;

    public rp0(zp0 zp0Var) {
        this.a = zp0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        zp0 zp0Var = this.a;
        zp0Var.g2 = i * 1000;
        zp0Var.a1(false, true);
    }

    @Override
    public final void n(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        zp0 zp0Var = this.a;
        int i3 = zp0Var.b2;
        int i4 = op0.w;
        if (i3 == 2) {
            zp0Var.h2 = i;
        } else {
            zp0Var.i2 = i;
        }
        zp0Var.k2.a.c(zp0Var.V0(), true);
        if (zp0Var.b2 == 3) {
            zp0Var.a1(true, true);
        } else {
            zp0Var.a1(false, false);
        }
        ko0 ko0Var = zp0Var.a2;
        int V0 = zp0Var.V0();
        for (int i5 = 0; i5 < ko0Var.f.getChildCount(); i5++) {
            View childAt = ko0Var.f.getChildAt(i5);
            if (childAt instanceof axb) {
                ko koVar = ((axb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = on6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                koVar.a();
                koVar.c(G, true, true);
            }
            if (childAt instanceof kb2) {
                kb2 kb2Var = (kb2) childAt;
                int F = ko0Var.F(kb2Var.getChat());
                boolean V = dg2.V(kb2Var.x);
                if (kb2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = on6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751349;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = on6.M0(i2, null);
                    }
                    kb2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    kb2Var.setSubtitle(on6.G(V0, str, new Object[0]));
                }
            }
        }
        ko0Var.g(8);
        ko0Var.m(ko0Var.e.size() - 12, 12);
    }

    @Override
    public final void q() {
    }
}
