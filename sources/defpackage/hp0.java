package defpackage;
public final class hp0 extends gp0 {
    @Override
    public final void d() {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int i3 = 3;
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        this.c.setLayoutParams(g2i.d(40, 40.0f, i | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = rf6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i4 = i2 | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = 69.0f;
        }
        if (z) {
            f2 = 69.0f;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(g2i.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = rf6.a0;
        if (z2) {
            i3 = 5;
        }
        int i5 = i3 | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = 69.0f;
        }
        if (z2) {
            f4 = 69.0f;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(g2i.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
    }

    public void setGiveaway(upc upcVar) {
        bwe.W(this.e, ave.l5, this.a);
        boolean z = upcVar instanceof wpc;
        yg0 yg0Var = this.d;
        nd0 nd0Var = this.b;
        if (z) {
            wpc wpcVar = (wpc) upcVar;
            nd0Var.f(26);
            yg0Var.k(rf6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) wpcVar.stars));
            setSubtitle(rf6.G(wpcVar.quantity, "AmongWinners", new Object[0]));
        } else if (upcVar instanceof vpc) {
            yg0Var.k(rf6.M0(2131753283, null));
            nd0Var.f(16);
            vpc vpcVar = (vpc) upcVar;
            int i = vpcVar.months;
            if (i == 12) {
                nd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                nd0Var.h(-10703110, -12481584);
            } else {
                nd0Var.h(-6631068, -11945404);
            }
            setSubtitle(rf6.G(upcVar.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", rf6.G(vpcVar.months, "Months", new Object[0])));
        }
        wf0 wf0Var = this.c;
        wf0Var.setImageDrawable(nd0Var);
        wf0Var.setRoundRadius(pm.M(20.0f));
    }
}
