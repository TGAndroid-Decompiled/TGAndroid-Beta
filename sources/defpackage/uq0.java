package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uq0 implements cxc {
    public final yq0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public uq0(yq0 yq0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = yq0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        yq0 yq0Var = this.a;
        yq0Var.dismiss();
        if (this.b != null) {
            e T = LaunchActivity.T();
            if (T != null) {
                wx1 oa = wx1.oa(this.c);
                oa.whenFullyVisible(new vq0(oa, this.d, (byte) 0));
                T.presentFragment(oa);
                return;
            }
            return;
        }
        cn.h3(new a30(yq0Var, this.e, (byte) 16), 220L);
    }
}
