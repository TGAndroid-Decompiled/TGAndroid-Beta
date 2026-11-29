package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q0 extends g4a {
    public final w3a[] f2;
    public final s0 g2;

    public q0(s0 s0Var, Context context, Integer num, wqb wqbVar, w3a[] w3aVarArr) {
        super(null, context, true, num, 15, wqbVar);
        this.g2 = s0Var;
        this.f2 = w3aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && e0b.v(this.g2.a, false).k(tL_starGiftUnique.id) != null && ye7.f1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.c2 = l;
        s0Var.b1();
        s0Var.a1();
        w3a w3aVar = this.f2[0];
        if (w3aVar != null) {
            s0Var.d2 = null;
            w3aVar.dismiss();
        }
    }
}
