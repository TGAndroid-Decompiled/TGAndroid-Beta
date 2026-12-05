package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ea8 extends g8a {
    public final ha8 f2;
    public final w7a[] g2;
    public final ia8 h2;

    public ea8(ia8 ia8Var, e eVar, Context context, Integer num, int i, hvb hvbVar, int i2, int i3, ha8 ha8Var, w7a[] w7aVarArr) {
        super(eVar, context, true, num, i, true, hvbVar, i2, i3);
        this.h2 = ia8Var;
        this.f2 = ha8Var;
        this.g2 = w7aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        ia8 ia8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!ia8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    ia8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    ia8Var.r = null;
                } else {
                    return;
                }
            } else {
                ia8Var.s = null;
                ia8Var.r = kh7.p0(tL_starGiftUnique);
            }
            ia8Var.J = null;
            ia8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            ia8Var.n = longValue;
            ia8Var.r = null;
            ia8Var.s = null;
            ia8Var.J = null;
        }
        this.f2.b(true);
        ia8Var.j(true);
        ia8Var.i();
        ia8Var.f(true);
        w7a w7aVar = this.g2[0];
        if (w7aVar != null) {
            ia8Var.p0 = null;
            w7aVar.dismiss();
        }
    }
}
