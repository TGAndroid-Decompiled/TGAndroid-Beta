package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class id9 extends jaa {
    public final kd9 f2;
    public final y9a[] g2;
    public final ld9 h2;

    public id9(ld9 ld9Var, ld9 ld9Var2, Activity activity, Integer num, kd9 kd9Var, y9a[] y9aVarArr) {
        super(ld9Var2, activity, false, num, 2, null);
        this.h2 = ld9Var;
        this.f2 = kd9Var;
        this.g2 = y9aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            ld9 ld9Var = this.h2;
            i = ((e) ld9Var).currentAccount;
            my6 d0 = my6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            y9a y9aVar = this.g2[0];
            if (y9aVar != null) {
                ld9Var.n = null;
                y9aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(r9a r9aVar, ud9 ud9Var) {
        int i;
        ld9 ld9Var = this.h2;
        i = ((e) ld9Var).currentAccount;
        my6.d0(i).d2(ud9Var.f);
        this.f2.a(true);
        y9a y9aVar = this.g2[0];
        if (y9aVar != null) {
            ld9Var.n = null;
            y9aVar.dismiss();
        }
    }
}
