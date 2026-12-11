package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q0 extends e9a {
    public final u8a[] f2;
    public final s0 g2;

    public q0(s0 s0Var, Context context, Integer num, ewb ewbVar, u8a[] u8aVarArr) {
        super(null, context, true, num, 15, ewbVar);
        this.g2 = s0Var;
        this.f2 = u8aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && o5b.v(this.g2.a, false).k(tL_starGiftUnique.id) != null && li7.e1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        u8a u8aVar = this.f2[0];
        if (u8aVar != null) {
            s0Var.Z1 = null;
            u8aVar.dismiss();
        }
    }
}
