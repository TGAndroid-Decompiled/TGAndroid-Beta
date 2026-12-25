package defpackage;

import android.view.View;
public final class qq0 implements cl, l5b, ic2, xa4 {
    public final yq0 a;

    public qq0(yq0 yq0Var) {
        this.a = yq0Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        yq0 yq0Var = this.a;
        yq0Var.g2 = i * 1000;
        yq0Var.b1(false, true);
    }

    @Override
    public final void j(int i) {
        String str;
        int i2;
        String M0;
        String str2;
        String G;
        yq0 yq0Var = this.a;
        int i3 = yq0Var.b2;
        int i4 = nq0.w;
        if (i3 == 2) {
            yq0Var.h2 = i;
        } else {
            yq0Var.i2 = i;
        }
        yq0Var.k2.a.c(yq0Var.W0(), true);
        if (yq0Var.b2 == 3) {
            yq0Var.b1(true, true);
        } else {
            yq0Var.b1(false, false);
        }
        jp0 jp0Var = yq0Var.a2;
        int W0 = yq0Var.W0();
        for (int i5 = 0; i5 < jp0Var.f.getChildCount(); i5++) {
            View childAt = jp0Var.f.getChildAt(i5);
            if (childAt instanceof wxb) {
                kp kpVar = ((wxb) childAt).r;
                if (W0 <= 0) {
                    G = "";
                } else {
                    G = uo6.G(W0, "BoostingBoostsCountTitle", Integer.valueOf(W0));
                }
                kpVar.a();
                kpVar.c(G, true, true);
            }
            if (childAt instanceof jc2) {
                jc2 jc2Var = (jc2) childAt;
                int F = jp0Var.F(jc2Var.getChat());
                boolean V = fh2.V(jc2Var.x);
                if (jc2Var.y) {
                    if (F >= 1) {
                        if (V) {
                            str2 = "Subscribers";
                        } else {
                            str2 = "Members";
                        }
                        M0 = uo6.G(F, str2, new Object[0]);
                    } else {
                        if (V) {
                            i2 = 2131751313;
                        } else {
                            i2 = 2131754872;
                        }
                        M0 = uo6.M0(i2, null);
                    }
                    jc2Var.setSubtitle(M0);
                } else {
                    if (V) {
                        str = "BoostingChannelWillReceiveBoost";
                    } else {
                        str = "BoostingGroupWillReceiveBoost";
                    }
                    jc2Var.setSubtitle(uo6.G(W0, str, new Object[0]));
                }
            }
        }
        jp0Var.g(8);
        jp0Var.m(jp0Var.e.size() - 12, 12);
    }

    @Override
    public final void o() {
    }
}
