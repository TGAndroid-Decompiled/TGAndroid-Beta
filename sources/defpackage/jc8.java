package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jc8 extends jaa {
    public final mc8 f2;
    public final y9a[] g2;
    public final nc8 h2;

    public jc8(nc8 nc8Var, e eVar, Context context, Integer num, int i, rxb rxbVar, int i2, int i3, mc8 mc8Var, y9a[] y9aVarArr) {
        super(eVar, context, true, num, i, true, rxbVar, i2, i3);
        this.h2 = nc8Var;
        this.f2 = mc8Var;
        this.g2 = y9aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        nc8 nc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!nc8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    nc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    nc8Var.r = null;
                } else {
                    return;
                }
            } else {
                nc8Var.s = null;
                nc8Var.r = ij7.p0(tL_starGiftUnique);
            }
            nc8Var.J = null;
            nc8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            nc8Var.n = longValue;
            nc8Var.r = null;
            nc8Var.s = null;
            nc8Var.J = null;
        }
        this.f2.b(true);
        nc8Var.j(true);
        nc8Var.i();
        nc8Var.f(true);
        y9a y9aVar = this.g2[0];
        if (y9aVar != null) {
            nc8Var.p0 = null;
            y9aVar.dismiss();
        }
    }
}
