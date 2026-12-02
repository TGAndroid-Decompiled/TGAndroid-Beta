package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class no0 extends mo0 {
    @Override
    public final void d() {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int i3 = 3;
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        this.c.setLayoutParams(tye.d(40, 40.0f, i | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = pf6.a0;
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
        this.d.setLayoutParams(tye.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = pf6.a0;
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
        this.e.setLayoutParams(tye.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        vub.W(this.e, xtb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        cg0 cg0Var = this.d;
        oc0 oc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            oc0Var.f(26);
            cg0Var.k(pf6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(pf6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            cg0Var.k(pf6.M0(2131753313, null));
            oc0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                oc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                oc0Var.h(-10703110, -12481584);
            } else {
                oc0Var.h(-6631068, -11945404);
            }
            setSubtitle(pf6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", pf6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        af0 af0Var = this.c;
        af0Var.setImageDrawable(oc0Var);
        af0Var.setRoundRadius(ol.M(20.0f));
    }
}
