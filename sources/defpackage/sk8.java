package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class sk8 extends xja {
    public final vk8 i2;
    public final oja[] j2;
    public final wk8 k2;

    public sk8(wk8 wk8Var, e eVar, Context context, Integer num, int i, h8c h8cVar, int i2, int i3, vk8 vk8Var, oja[] ojaVarArr) {
        super(eVar, context, true, num, i, true, h8cVar, i2, i3);
        this.k2 = wk8Var;
        this.i2 = vk8Var;
        this.j2 = ojaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        wk8 wk8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (!wk8Var.q0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    wk8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    wk8Var.r = null;
                } else {
                    return;
                }
            } else {
                wk8Var.s = null;
                wk8Var.r = pq7.p0(tL_starGiftUnique);
            }
            wk8Var.M = null;
            wk8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            wk8Var.n = longValue;
            wk8Var.r = null;
            wk8Var.s = null;
            wk8Var.M = null;
        }
        this.i2.b(true);
        wk8Var.j(true);
        wk8Var.i();
        wk8Var.f(true);
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            wk8Var.s0 = null;
            ojaVar.dismiss();
        }
    }
}
