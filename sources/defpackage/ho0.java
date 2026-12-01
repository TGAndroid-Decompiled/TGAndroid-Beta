package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ho0 implements shc {
    public final lo0 a;
    public final TL_stories.TL_prepaidStarsGiveaway b;
    public final long c;
    public final long d;
    public final TL_stories.PrepaidGiveaway e;

    public ho0(lo0 lo0Var, TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway, long j, long j2, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.a = lo0Var;
        this.b = tL_prepaidStarsGiveaway;
        this.c = j;
        this.d = j2;
        this.e = prepaidGiveaway;
    }

    @Override
    public final void a(Object obj) {
        Void r6 = (Void) obj;
        lo0 lo0Var = this.a;
        lo0Var.dismiss();
        if (this.b != null) {
            e S = LaunchActivity.S();
            if (S != null) {
                ov1 fa = ov1.fa(this.c);
                fa.whenFullyVisible(new io0(fa, this.d, (byte) 0));
                S.presentFragment(fa);
                return;
            }
            return;
        }
        gl.e3(new j30(lo0Var, this.e, (byte) 13), 220L);
    }
}
