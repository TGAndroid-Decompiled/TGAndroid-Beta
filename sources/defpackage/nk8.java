package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class nk8 extends pja {
    public final qk8 i2;
    public final gja[] j2;
    public final rk8 k2;

    public nk8(rk8 rk8Var, e eVar, Context context, Integer num, int i, krd krdVar, int i2, int i3, qk8 qk8Var, gja[] gjaVarArr) {
        super(eVar, context, true, num, i, true, krdVar, i2, i3);
        this.k2 = rk8Var;
        this.i2 = qk8Var;
        this.j2 = gjaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        rk8 rk8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (!rk8Var.q0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    rk8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    rk8Var.r = null;
                } else {
                    return;
                }
            } else {
                rk8Var.s = null;
                rk8Var.r = kq7.q0(tL_starGiftUnique);
            }
            rk8Var.M = null;
            rk8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            rk8Var.n = longValue;
            rk8Var.r = null;
            rk8Var.s = null;
            rk8Var.M = null;
        }
        this.i2.b(true);
        rk8Var.j(true);
        rk8Var.i();
        rk8Var.f(true);
        gja gjaVar = this.j2[0];
        if (gjaVar != null) {
            rk8Var.s0 = null;
            gjaVar.dismiss();
        }
    }
}
