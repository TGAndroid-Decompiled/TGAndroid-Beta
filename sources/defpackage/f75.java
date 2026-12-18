package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class f75 extends wla {
    public final u75 t2;

    public f75(u75 u75Var, Context context, int i, TL_stars.StarGift starGift, long j, a75 a75Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, a75Var, z, z2);
        this.t2 = u75Var;
    }

    @Override
    public final d51 U0() {
        u75 u75Var = this.t2;
        return new d51(u75Var.c, u75Var.K0);
    }
}
