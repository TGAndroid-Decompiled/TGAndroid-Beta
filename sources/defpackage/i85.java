package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class i85 extends fna {
    public final x85 t2;

    public i85(x85 x85Var, Context context, int i, TL_stars.StarGift starGift, long j, d85 d85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, d85Var, z, z2);
        this.t2 = x85Var;
    }

    @Override
    public final x51 V0() {
        x85 x85Var = this.t2;
        return new x51(x85Var.c, x85Var.K0);
    }
}
