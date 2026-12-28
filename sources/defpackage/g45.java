package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class g45 extends dda {
    public final w45 t2;

    public g45(w45 w45Var, Context context, int i, TL_stars.StarGift starGift, long j, b45 b45Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, b45Var, z, z2);
        this.t2 = w45Var;
    }

    @Override
    public final u41 V0() {
        w45 w45Var = this.t2;
        return new u41(w45Var.c, w45Var.K0);
    }
}
