package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vp0 implements yvc {
    public final zp0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public vp0(zp0 zp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = zp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        zp0 zp0Var = this.a;
        zp0Var.dismiss();
        if (this.b != null) {
            e S = LaunchActivity.S();
            if (S != null) {
                zw1 ka = zw1.ka(this.c);
                ka.whenFullyVisible(new wp0(ka, this.d, (byte) 0));
                S.presentFragment(ka);
                return;
            }
            return;
        }
        cm.g3(new n40(zp0Var, this.e, (byte) 15), 220L);
    }
}
