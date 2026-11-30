package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class c78 extends f5a {
    public final f78 f2;
    public final v4a[] g2;
    public final g78 h2;

    public c78(g78 g78Var, e eVar, Context context, Integer num, int i, trb trbVar, int i2, int i3, f78 f78Var, v4a[] v4aVarArr) {
        super(eVar, context, true, num, i, true, trbVar, i2, i3);
        this.h2 = g78Var;
        this.f2 = f78Var;
        this.g2 = v4aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        g78 g78Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!g78Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    g78Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    g78Var.r = null;
                } else {
                    return;
                }
            } else {
                g78Var.s = null;
                g78Var.r = ef7.p0(tL_starGiftUnique);
            }
            g78Var.J = null;
            g78Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            g78Var.n = longValue;
            g78Var.r = null;
            g78Var.s = null;
            g78Var.J = null;
        }
        this.f2.b(true);
        g78Var.j(true);
        g78Var.i();
        g78Var.f(true);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            g78Var.p0 = null;
            v4aVar.dismiss();
        }
    }
}
