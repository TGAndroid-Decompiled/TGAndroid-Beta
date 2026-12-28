package defpackage;
public final class op0 extends np0 {
    @Override
    public final void d() {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int i3 = 3;
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        this.c.setLayoutParams(nqh.d(40, 40.0f, i | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = ki6.a0;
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
        this.d.setLayoutParams(nqh.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ki6.a0;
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
        this.e.setLayoutParams(nqh.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
    }

    public void setGiveaway(gkc gkcVar) {
        cke.W(this.e, aje.l5, this.a);
        boolean z = gkcVar instanceof ikc;
        eh0 eh0Var = this.d;
        sd0 sd0Var = this.b;
        if (z) {
            ikc ikcVar = (ikc) gkcVar;
            sd0Var.f(26);
            eh0Var.k(ki6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) ikcVar.stars));
            setSubtitle(ki6.G(ikcVar.quantity, "AmongWinners", new Object[0]));
        } else if (gkcVar instanceof hkc) {
            eh0Var.k(ki6.M0(2131753283, null));
            sd0Var.f(16);
            hkc hkcVar = (hkc) gkcVar;
            int i = hkcVar.months;
            if (i == 12) {
                sd0Var.h(-31392, -2796986);
            } else if (i == 6) {
                sd0Var.h(-10703110, -12481584);
            } else {
                sd0Var.h(-6631068, -11945404);
            }
            setSubtitle(ki6.G(gkcVar.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", ki6.G(hkcVar.months, "Months", new Object[0])));
        }
        cg0 cg0Var = this.c;
        cg0Var.setImageDrawable(sd0Var);
        cg0Var.setRoundRadius(nm.M(20.0f));
    }
}
