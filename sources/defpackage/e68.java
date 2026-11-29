package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class e68 extends g4a {
    public final h68 f2;
    public final w3a[] g2;
    public final i68 h2;

    public e68(i68 i68Var, e eVar, Context context, Integer num, int i, wqb wqbVar, int i2, int i3, h68 h68Var, w3a[] w3aVarArr) {
        super(eVar, context, true, num, i, true, wqbVar, i2, i3);
        this.h2 = i68Var;
        this.f2 = h68Var;
        this.g2 = w3aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        i68 i68Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!i68Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    i68Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    i68Var.r = null;
                } else {
                    return;
                }
            } else {
                i68Var.s = null;
                i68Var.r = ye7.p0(tL_starGiftUnique);
            }
            i68Var.J = null;
            i68Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            i68Var.n = longValue;
            i68Var.r = null;
            i68Var.s = null;
            i68Var.J = null;
        }
        this.f2.b(true);
        i68Var.j(true);
        i68Var.i();
        i68Var.f(true);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            i68Var.p0 = null;
            w3aVar.dismiss();
        }
    }
}
