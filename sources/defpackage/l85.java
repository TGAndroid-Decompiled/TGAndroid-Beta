package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class l85 extends nma {
    public final b95 t2;

    public l85(b95 b95Var, Context context, int i, TL_stars.StarGift starGift, long j, g85 g85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, g85Var, z, z2);
        this.t2 = b95Var;
    }

    @Override
    public final b61 V0() {
        b95 b95Var = this.t2;
        return new b61(b95Var.c, b95Var.K0);
    }
}
