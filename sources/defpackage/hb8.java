package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class hb8 extends e9a {
    public final kb8 f2;
    public final u8a[] g2;
    public final lb8 h2;

    public hb8(lb8 lb8Var, e eVar, Context context, Integer num, int i, ewb ewbVar, int i2, int i3, kb8 kb8Var, u8a[] u8aVarArr) {
        super(eVar, context, true, num, i, true, ewbVar, i2, i3);
        this.h2 = lb8Var;
        this.f2 = kb8Var;
        this.g2 = u8aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        lb8 lb8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!lb8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    lb8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    lb8Var.r = null;
                } else {
                    return;
                }
            } else {
                lb8Var.s = null;
                lb8Var.r = li7.p0(tL_starGiftUnique);
            }
            lb8Var.J = null;
            lb8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            lb8Var.n = longValue;
            lb8Var.r = null;
            lb8Var.s = null;
            lb8Var.J = null;
        }
        this.f2.b(true);
        lb8Var.j(true);
        lb8Var.i();
        lb8Var.f(true);
        u8a u8aVar = this.g2[0];
        if (u8aVar != null) {
            lb8Var.p0 = null;
            u8aVar.dismiss();
        }
    }
}
