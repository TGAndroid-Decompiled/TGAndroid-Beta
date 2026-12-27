package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rq0 implements qhe {
    public final vq0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public rq0(vq0 vq0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = vq0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        vq0 vq0Var = this.a;
        vq0Var.dismiss();
        if (this.b != null) {
            e T = LaunchActivity.T();
            if (T != null) {
                rx1 ra = rx1.ra(this.c);
                ra.whenFullyVisible(new sq0(ra, this.d, (byte) 0));
                T.presentFragment(ra);
                return;
            }
            return;
        }
        an.i3(new y20(vq0Var, this.e, (byte) 16), 220L);
    }
}
