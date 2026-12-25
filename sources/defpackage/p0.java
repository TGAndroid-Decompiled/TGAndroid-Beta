package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p0 extends xia {
    public final oia[] i2;
    public final r0 j2;

    public p0(r0 r0Var, Context context, Integer num, z6c z6cVar, oia[] oiaVarArr) {
        super(null, context, true, num, 15, z6cVar);
        this.j2 = r0Var;
        this.i2 = oiaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && zfb.v(this.j2.a, false).k(tL_starGiftUnique.id) != null && cq7.g1().getInt("statusgiftpage", 0) < 2) {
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
        oia oiaVar = this.i2[0];
        if (oiaVar != null) {
            r0Var.c2 = null;
            oiaVar.dismiss();
        }
    }
}
