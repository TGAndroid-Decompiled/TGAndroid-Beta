package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class v88 extends x6a {
    public final y88 f2;
    public final n6a[] g2;
    public final z88 h2;

    public v88(z88 z88Var, e eVar, Context context, Integer num, int i, rtb rtbVar, int i2, int i3, y88 y88Var, n6a[] n6aVarArr) {
        super(eVar, context, true, num, i, true, rtbVar, i2, i3);
        this.h2 = z88Var;
        this.f2 = y88Var;
        this.g2 = n6aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        z88 z88Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!z88Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    z88Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    z88Var.r = null;
                } else {
                    return;
                }
            } else {
                z88Var.s = null;
                z88Var.r = yg7.p0(tL_starGiftUnique);
            }
            z88Var.J = null;
            z88Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            z88Var.n = longValue;
            z88Var.r = null;
            z88Var.s = null;
            z88Var.J = null;
        }
        this.f2.b(true);
        z88Var.j(true);
        z88Var.i();
        z88Var.f(true);
        n6a n6aVar = this.g2[0];
        if (n6aVar != null) {
            z88Var.p0 = null;
            n6aVar.dismiss();
        }
    }
}
