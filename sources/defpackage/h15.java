package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class h15 extends eca {
    public final w15 q2;

    public h15(w15 w15Var, Context context, int i, TL_stars.StarGift starGift, long j, c15 c15Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, c15Var, z, z2);
        this.q2 = w15Var;
    }

    @Override
    public final h41 U0() {
        w15 w15Var = this.q2;
        return new h41(w15Var.c, w15Var.H0);
    }
}
