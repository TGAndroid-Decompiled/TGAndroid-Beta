package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class c88 extends e6a {
    public final f88 f2;
    public final u5a[] g2;
    public final g88 h2;

    public c88(g88 g88Var, e eVar, Context context, Integer num, int i, vsb vsbVar, int i2, int i3, f88 f88Var, u5a[] u5aVarArr) {
        super(eVar, context, true, num, i, true, vsbVar, i2, i3);
        this.h2 = g88Var;
        this.f2 = f88Var;
        this.g2 = u5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        g88 g88Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!g88Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    g88Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    g88Var.r = null;
                } else {
                    return;
                }
            } else {
                g88Var.s = null;
                g88Var.r = fg7.p0(tL_starGiftUnique);
            }
            g88Var.J = null;
            g88Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            g88Var.n = longValue;
            g88Var.r = null;
            g88Var.s = null;
            g88Var.J = null;
        }
        this.f2.b(true);
        g88Var.j(true);
        g88Var.i();
        g88Var.f(true);
        u5a u5aVar = this.g2[0];
        if (u5aVar != null) {
            g88Var.p0 = null;
            u5aVar.dismiss();
        }
    }
}
