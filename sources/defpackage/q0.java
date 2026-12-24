package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q0 extends jca {
    public final zba[] f2;
    public final s0 g2;

    public q0(s0 s0Var, Context context, Integer num, k0c k0cVar, zba[] zbaVarArr) {
        super(null, context, true, num, 15, k0cVar);
        this.g2 = s0Var;
        this.f2 = zbaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && a9b.v(this.g2.a, false).k(tL_starGiftUnique.id) != null && pk7.e1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.W0();
        s0Var.V0();
        zba zbaVar = this.f2[0];
        if (zbaVar != null) {
            s0Var.Z1 = null;
            zbaVar.dismiss();
        }
    }
}
