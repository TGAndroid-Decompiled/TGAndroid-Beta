package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p0 extends xja {
    public final oja[] i2;
    public final r0 j2;

    public p0(r0 r0Var, Context context, Integer num, h8c h8cVar, oja[] ojaVarArr) {
        super(null, context, true, num, 15, h8cVar);
        this.j2 = r0Var;
        this.i2 = ojaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && ygb.v(this.j2.a, false).k(tL_starGiftUnique.id) != null && pq7.f1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        oja ojaVar = this.i2[0];
        if (ojaVar != null) {
            r0Var.c2 = null;
            ojaVar.dismiss();
        }
    }
}
