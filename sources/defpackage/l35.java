package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class l35 extends xfa {
    public final a45 q2;

    public l35(a45 a45Var, Context context, int i, TL_stars.StarGift starGift, long j, g35 g35Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, g35Var, z, z2);
        this.q2 = a45Var;
    }

    @Override
    public final j41 V0() {
        a45 a45Var = this.q2;
        return new j41(a45Var.c, a45Var.H0);
    }
}
