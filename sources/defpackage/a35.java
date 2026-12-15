package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class a35 extends yda {
    public final p35 q2;

    public a35(p35 p35Var, Context context, int i, TL_stars.StarGift starGift, long j, v25 v25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, v25Var, z, z2);
        this.q2 = p35Var;
    }

    @Override
    public final m41 U0() {
        p35 p35Var = this.q2;
        return new m41(p35Var.c, p35Var.H0);
    }
}
