package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class n85 extends nna {
    public final c95 t2;

    public n85(c95 c95Var, Context context, int i, TL_stars.StarGift starGift, long j, i85 i85Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, i85Var, z, z2);
        this.t2 = c95Var;
    }

    @Override
    public final d61 V0() {
        c95 c95Var = this.t2;
        return new d61(c95Var.c, c95Var.K0);
    }
}
