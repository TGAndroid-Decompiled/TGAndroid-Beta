package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class r05 extends kaa {
    public final g15 q2;

    public r05(g15 g15Var, Context context, int i, TL_stars.StarGift starGift, long j, m05 m05Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, m05Var, z, z2);
        this.q2 = g15Var;
    }

    @Override
    public final b41 U0() {
        g15 g15Var = this.q2;
        return new b41(g15Var.c, g15Var.H0);
    }
}
