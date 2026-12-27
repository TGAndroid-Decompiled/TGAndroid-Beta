package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p0 extends pja {
    public final gja[] i2;
    public final r0 j2;

    public p0(r0 r0Var, Context context, Integer num, krd krdVar, gja[] gjaVarArr) {
        super(null, context, true, num, 15, krdVar);
        this.j2 = r0Var;
        this.i2 = gjaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && sgb.v(this.j2.a, false).k(tL_starGiftUnique.id) != null && kq7.g1().getInt("statusgiftpage", 0) < 2) {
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
        gja gjaVar = this.i2[0];
        if (gjaVar != null) {
            r0Var.c2 = null;
            gjaVar.dismiss();
        }
    }
}
