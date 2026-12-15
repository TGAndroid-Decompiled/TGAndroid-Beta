package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class d35 extends bea {
    public final s35 q2;

    public d35(s35 s35Var, Context context, int i, TL_stars.StarGift starGift, long j, y25 y25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, y25Var, z, z2);
        this.q2 = s35Var;
    }

    @Override
    public final m41 U0() {
        s35 s35Var = this.q2;
        return new m41(s35Var.c, s35Var.H0);
    }
}
