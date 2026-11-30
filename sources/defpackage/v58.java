package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class v58 extends y3a {
    public final y58 f2;
    public final o3a[] g2;
    public final z58 h2;

    public v58(z58 z58Var, e eVar, Context context, Integer num, int i, kqb kqbVar, int i2, int i3, y58 y58Var, o3a[] o3aVarArr) {
        super(eVar, context, true, num, i, true, kqbVar, i2, i3);
        this.h2 = z58Var;
        this.f2 = y58Var;
        this.g2 = o3aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        z58 z58Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!z58Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    z58Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    z58Var.r = null;
                } else {
                    return;
                }
            } else {
                z58Var.s = null;
                z58Var.r = ce7.p0(tL_starGiftUnique);
            }
            z58Var.J = null;
            z58Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            z58Var.n = longValue;
            z58Var.r = null;
            z58Var.s = null;
            z58Var.J = null;
        }
        this.f2.b(true);
        z58Var.j(true);
        z58Var.i();
        z58Var.f(true);
        o3a o3aVar = this.g2[0];
        if (o3aVar != null) {
            z58Var.p0 = null;
            o3aVar.dismiss();
        }
    }
}
