package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class f88 extends h6a {
    public final i88 f2;
    public final x5a[] g2;
    public final j88 h2;

    public f88(j88 j88Var, e eVar, Context context, Integer num, int i, ysb ysbVar, int i2, int i3, i88 i88Var, x5a[] x5aVarArr) {
        super(eVar, context, true, num, i, true, ysbVar, i2, i3);
        this.h2 = j88Var;
        this.f2 = i88Var;
        this.g2 = x5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        j88 j88Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!j88Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    j88Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    j88Var.r = null;
                } else {
                    return;
                }
            } else {
                j88Var.s = null;
                j88Var.r = fg7.p0(tL_starGiftUnique);
            }
            j88Var.J = null;
            j88Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            j88Var.n = longValue;
            j88Var.r = null;
            j88Var.s = null;
            j88Var.J = null;
        }
        this.f2.b(true);
        j88Var.j(true);
        j88Var.i();
        j88Var.f(true);
        x5a x5aVar = this.g2[0];
        if (x5aVar != null) {
            j88Var.p0 = null;
            x5aVar.dismiss();
        }
    }
}
