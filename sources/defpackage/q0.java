package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q0 extends h6a {
    public final x5a[] f2;
    public final s0 g2;

    public q0(s0 s0Var, Context context, Integer num, ysb ysbVar, x5a[] x5aVarArr) {
        super(null, context, true, num, 15, ysbVar);
        this.g2 = s0Var;
        this.f2 = x5aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && i2b.v(this.g2.a, false).k(tL_starGiftUnique.id) != null && fg7.e1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        x5a x5aVar = this.f2[0];
        if (x5aVar != null) {
            s0Var.Z1 = null;
            x5aVar.dismiss();
        }
    }
}
