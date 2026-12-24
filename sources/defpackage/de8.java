package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class de8 extends jca {
    public final ge8 f2;
    public final zba[] g2;
    public final he8 h2;

    public de8(he8 he8Var, e eVar, Context context, Integer num, int i, k0c k0cVar, int i2, int i3, ge8 ge8Var, zba[] zbaVarArr) {
        super(eVar, context, true, num, i, true, k0cVar, i2, i3);
        this.h2 = he8Var;
        this.f2 = ge8Var;
        this.g2 = zbaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        he8 he8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!he8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    he8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    he8Var.r = null;
                } else {
                    return;
                }
            } else {
                he8Var.s = null;
                he8Var.r = pk7.p0(tL_starGiftUnique);
            }
            he8Var.J = null;
            he8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            he8Var.n = longValue;
            he8Var.r = null;
            he8Var.s = null;
            he8Var.J = null;
        }
        this.f2.b(true);
        he8Var.j(true);
        he8Var.i();
        he8Var.f(true);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            he8Var.p0 = null;
            zbaVar.dismiss();
        }
    }
}
