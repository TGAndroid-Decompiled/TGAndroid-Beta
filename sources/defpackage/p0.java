package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p0 extends v9a {
    public final m9a[] i2;
    public final r0 j2;

    public p0(r0 r0Var, Context context, Integer num, wie wieVar, m9a[] m9aVarArr) {
        super(null, context, true, num, 15, wieVar);
        this.j2 = r0Var;
        this.i2 = m9aVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && o5b.v(this.j2.a, false).k(tL_starGiftUnique.id) != null && gj7.g1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        m9a m9aVar = this.i2[0];
        if (m9aVar != null) {
            r0Var.c2 = null;
            m9aVar.dismiss();
        }
    }
}
