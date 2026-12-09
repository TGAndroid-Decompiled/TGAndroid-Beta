package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class qb8 extends m9a {
    public final tb8 f2;
    public final c9a[] g2;
    public final ub8 h2;

    public qb8(ub8 ub8Var, e eVar, Context context, Integer num, int i, iwb iwbVar, int i2, int i3, tb8 tb8Var, c9a[] c9aVarArr) {
        super(eVar, context, true, num, i, true, iwbVar, i2, i3);
        this.h2 = ub8Var;
        this.f2 = tb8Var;
        this.g2 = c9aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        ub8 ub8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!ub8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    ub8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    ub8Var.r = null;
                } else {
                    return;
                }
            } else {
                ub8Var.s = null;
                ub8Var.r = xi7.p0(tL_starGiftUnique);
            }
            ub8Var.J = null;
            ub8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            ub8Var.n = longValue;
            ub8Var.r = null;
            ub8Var.s = null;
            ub8Var.J = null;
        }
        this.f2.b(true);
        ub8Var.j(true);
        ub8Var.i();
        ub8Var.f(true);
        c9a c9aVar = this.g2[0];
        if (c9aVar != null) {
            ub8Var.p0 = null;
            c9aVar.dismiss();
        }
    }
}
