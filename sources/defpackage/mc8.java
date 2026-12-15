package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class mc8 extends maa {
    public final pc8 f2;
    public final baa[] g2;
    public final qc8 h2;

    public mc8(qc8 qc8Var, e eVar, Context context, Integer num, int i, yxb yxbVar, int i2, int i3, pc8 pc8Var, baa[] baaVarArr) {
        super(eVar, context, true, num, i, true, yxbVar, i2, i3);
        this.h2 = qc8Var;
        this.f2 = pc8Var;
        this.g2 = baaVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        qc8 qc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!qc8Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    qc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    qc8Var.r = null;
                } else {
                    return;
                }
            } else {
                qc8Var.s = null;
                qc8Var.r = lj7.p0(tL_starGiftUnique);
            }
            qc8Var.J = null;
            qc8Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            qc8Var.n = longValue;
            qc8Var.r = null;
            qc8Var.s = null;
            qc8Var.J = null;
        }
        this.f2.b(true);
        qc8Var.j(true);
        qc8Var.i();
        qc8Var.f(true);
        baa baaVar = this.g2[0];
        if (baaVar != null) {
            qc8Var.p0 = null;
            baaVar.dismiss();
        }
    }
}
