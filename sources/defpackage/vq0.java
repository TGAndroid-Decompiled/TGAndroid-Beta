package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vq0 implements kyc {
    public final zq0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public vq0(zq0 zq0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = zq0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        zq0 zq0Var = this.a;
        zq0Var.dismiss();
        if (this.b != null) {
            e T = LaunchActivity.T();
            if (T != null) {
                yx1 na = yx1.na(this.c);
                na.whenFullyVisible(new wq0(na, this.d, (byte) 0));
                T.presentFragment(na);
                return;
            }
            return;
        }
        cn.h3(new a30(zq0Var, this.e, (byte) 16), 220L);
    }
}
