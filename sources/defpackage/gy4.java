package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class gy4 extends l7a {
    public final vy4 u2;

    public gy4(vy4 vy4Var, Context context, int i, TL_stars.StarGift starGift, long j, by4 by4Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, by4Var, z, z2);
        this.u2 = vy4Var;
    }

    @Override
    public final e31 a1() {
        vy4 vy4Var = this.u2;
        return new e31(vy4Var.c, vy4Var.J0);
    }
}
