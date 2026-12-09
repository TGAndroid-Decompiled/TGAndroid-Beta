package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ep0 implements glc {
    public final ip0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public ep0(ip0 ip0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = ip0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        ip0 ip0Var = this.a;
        ip0Var.dismiss();
        if (this.b != null) {
            e S = LaunchActivity.S();
            if (S != null) {
                kw1 ga = kw1.ga(this.c);
                ga.whenFullyVisible(new fp0(ga, this.d, (byte) 0));
                S.presentFragment(ga);
                return;
            }
            return;
        }
        bm.g3(new f40(ip0Var, this.e, (byte) 14), 220L);
    }
}
