package defpackage;

import android.view.View;
public final class bp0 implements ak, dva, da2, g64 {
    public final jp0 a;

    public bp0(jp0 jp0Var) {
        this.a = jp0Var;
    }

    @Override
    public final void k(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        jp0 jp0Var = this.a;
        int i3 = jp0Var.Y1;
        int i4 = yo0.w;
        if (i3 == 2) {
            jp0Var.e2 = i;
        } else {
            jp0Var.f2 = i;
        }
        jp0Var.h2.a.c(jp0Var.V0(), true);
        if (jp0Var.Y1 == 3) {
            jp0Var.a1(true, true);
        } else {
            jp0Var.a1(false, false);
        }
        tn0 tn0Var = jp0Var.X1;
        int V0 = jp0Var.V0();
        for (int i5 = 0; i5 < tn0Var.f.getChildCount(); i5++) {
            View childAt = tn0Var.f.getChildAt(i5);
            if (childAt instanceof dnb) {
                io ioVar = ((dnb) childAt).r;
                if (V0 <= 0) {
                    G = "";
                } else {
                    G = jh6.G(V0, "BoostingBoostsCountTitle", Integer.valueOf(V0));
                }
                ioVar.a();
                ioVar.c(G, true, true);
            }
            if (childAt instanceof ea2) {
                ea2 ea2Var = (ea2) childAt;
                int F = tn0Var.F(ea2Var.getChat());
                boolean V = ve2.V(ea2Var.x);
                if (ea2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = jh6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751349;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = jh6.M0(i2, null);
                    }
                    ea2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    ea2Var.setSubtitle(jh6.G(V0, str, new Object[0]));
                }
            }
        }
        tn0Var.g(8);
        tn0Var.m(tn0Var.e.size() - 12, 12);
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        jp0 jp0Var = this.a;
        jp0Var.d2 = i * 1000;
        jp0Var.a1(false, true);
    }

    @Override
    public final void n() {
    }
}
