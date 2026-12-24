package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dp0 implements cqc {
    public final hp0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public dp0(hp0 hp0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = hp0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        hp0 hp0Var = this.a;
        hp0Var.dismiss();
        if (this.b != null) {
            e T = LaunchActivity.T();
            if (T != null) {
                zv1 fa = zv1.fa(this.c);
                fa.whenFullyVisible(new ep0(fa, this.d, (byte) 0));
                T.presentFragment(fa);
                return;
            }
            return;
        }
        bm.h3(new d40(hp0Var, this.e, (byte) 14), 220L);
    }
}
