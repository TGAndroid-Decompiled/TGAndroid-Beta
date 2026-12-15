package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class pc8 extends paa {
    public final sc8 f2;
    public final eaa[] g2;
    public final tc8 h2;

    public pc8(tc8 tc8Var, e eVar, Context context, Integer num, int i, cyb cybVar, int i2, int i3, sc8 sc8Var, eaa[] eaaVarArr) {
        super(eVar, context, true, num, i, true, cybVar, i2, i3);
        this.h2 = tc8Var;
        this.f2 = sc8Var;
        this.g2 = eaaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        tc8 tc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!tc8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    tc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    tc8Var.r = null;
                } else {
                    return;
                }
            } else {
                tc8Var.s = null;
                tc8Var.r = oj7.p0(tL_starGiftUnique);
            }
            tc8Var.J = null;
            tc8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            tc8Var.n = longValue;
            tc8Var.r = null;
            tc8Var.s = null;
            tc8Var.J = null;
        }
        this.f2.b(true);
        tc8Var.j(true);
        tc8Var.i();
        tc8Var.f(true);
        eaa eaaVar = this.g2[0];
        if (eaaVar != null) {
            tc8Var.p0 = null;
            eaaVar.dismiss();
        }
    }
}
