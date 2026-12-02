package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class to0 implements qic {
    public final xo0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public to0(xo0 xo0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = xo0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        xo0 xo0Var = this.a;
        xo0Var.dismiss();
        if (this.b != null) {
            e S = LaunchActivity.S();
            if (S != null) {
                bw1 ga = bw1.ga(this.c);
                ga.whenFullyVisible(new uo0(ga, this.d, (byte) 0));
                S.presentFragment(ga);
                return;
            }
            return;
        }
        ol.e3(new w30(xo0Var, this.e, (byte) 13), 220L);
    }
}
