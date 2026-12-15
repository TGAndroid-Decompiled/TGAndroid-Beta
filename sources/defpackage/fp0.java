package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fp0 implements xmc {
    public final jp0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public fp0(jp0 jp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = jp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        jp0 jp0Var = this.a;
        jp0Var.dismiss();
        if (this.b != null) {
            e S = LaunchActivity.S();
            if (S != null) {
                gw1 da = gw1.da(this.c);
                da.whenFullyVisible(new gp0(da, this.d, (byte) 0));
                S.presentFragment(da);
                return;
            }
            return;
        }
        bm.g3(new d40(jp0Var, this.e, (byte) 14), 220L);
    }
}
