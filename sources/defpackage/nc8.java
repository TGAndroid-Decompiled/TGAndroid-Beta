package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class nc8 extends naa {
    public final qc8 f2;
    public final caa[] g2;
    public final rc8 h2;

    public nc8(rc8 rc8Var, e eVar, Context context, Integer num, int i, ayb aybVar, int i2, int i3, qc8 qc8Var, caa[] caaVarArr) {
        super(eVar, context, true, num, i, true, aybVar, i2, i3);
        this.h2 = rc8Var;
        this.f2 = qc8Var;
        this.g2 = caaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        rc8 rc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!rc8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    rc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    rc8Var.r = null;
                } else {
                    return;
                }
            } else {
                rc8Var.s = null;
                rc8Var.r = mj7.p0(tL_starGiftUnique);
            }
            rc8Var.J = null;
            rc8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            rc8Var.n = longValue;
            rc8Var.r = null;
            rc8Var.s = null;
            rc8Var.J = null;
        }
        this.f2.b(true);
        rc8Var.j(true);
        rc8Var.i();
        rc8Var.f(true);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            rc8Var.p0 = null;
            caaVar.dismiss();
        }
    }
}
