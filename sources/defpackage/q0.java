package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q0 extends y3a {
    public final o3a[] f2;
    public final s0 g2;

    public q0(s0 s0Var, Context context, Integer num, kqb kqbVar, o3a[] o3aVarArr) {
        super(null, context, true, num, 15, kqbVar);
        this.g2 = s0Var;
        this.f2 = o3aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && wza.v(this.g2.a, false).k(tL_starGiftUnique.id) != null && ce7.e1().getInt("statusgiftpage", 0) < 2) {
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
        o3a o3aVar = this.f2[0];
        if (o3aVar != null) {
            s0Var.d2 = null;
            o3aVar.dismiss();
        }
    }
}
