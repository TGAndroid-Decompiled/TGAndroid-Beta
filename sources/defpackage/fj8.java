package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class fj8 extends iia {
    public final ij8 i2;
    public final zha[] j2;
    public final jj8 k2;

    public fj8(jj8 jj8Var, e eVar, Context context, Integer num, int i, f6c f6cVar, int i2, int i3, ij8 ij8Var, zha[] zhaVarArr) {
        super(eVar, context, true, num, i, true, f6cVar, i2, i3);
        this.k2 = jj8Var;
        this.i2 = ij8Var;
        this.j2 = zhaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        jj8 jj8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (!jj8Var.q0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    jj8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    jj8Var.r = null;
                } else {
                    return;
                }
            } else {
                jj8Var.s = null;
                jj8Var.r = ep7.p0(tL_starGiftUnique);
            }
            jj8Var.M = null;
            jj8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            jj8Var.n = longValue;
            jj8Var.r = null;
            jj8Var.s = null;
            jj8Var.M = null;
        }
        this.i2.b(true);
        jj8Var.j(true);
        jj8Var.i();
        jj8Var.f(true);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            jj8Var.s0 = null;
            zhaVar.dismiss();
        }
    }
}
