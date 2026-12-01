package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class g88 extends i6a {
    public final j88 f2;
    public final y5a[] g2;
    public final k88 h2;

    public g88(k88 k88Var, e eVar, Context context, Integer num, int i, atb atbVar, int i2, int i3, j88 j88Var, y5a[] y5aVarArr) {
        super(eVar, context, true, num, i, true, atbVar, i2, i3);
        this.h2 = k88Var;
        this.f2 = j88Var;
        this.g2 = y5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        k88 k88Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!k88Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    k88Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    k88Var.r = null;
                } else {
                    return;
                }
            } else {
                k88Var.s = null;
                k88Var.r = fg7.p0(tL_starGiftUnique);
            }
            k88Var.J = null;
            k88Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            k88Var.n = longValue;
            k88Var.r = null;
            k88Var.s = null;
            k88Var.J = null;
        }
        this.f2.b(true);
        k88Var.j(true);
        k88Var.i();
        k88Var.f(true);
        y5a y5aVar = this.g2[0];
        if (y5aVar != null) {
            k88Var.p0 = null;
            y5aVar.dismiss();
        }
    }
}
