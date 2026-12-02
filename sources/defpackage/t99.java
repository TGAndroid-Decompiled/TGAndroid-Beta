package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class t99 extends y6a {
    public final v99 f2;
    public final o6a[] g2;
    public final w99 h2;

    public t99(w99 w99Var, w99 w99Var2, Activity activity, Integer num, v99 v99Var, o6a[] o6aVarArr) {
        super(w99Var2, activity, false, num, 2, null);
        this.h2 = w99Var;
        this.f2 = v99Var;
        this.g2 = o6aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            w99 w99Var = this.h2;
            i = ((e) w99Var).currentAccount;
            hw6 d0 = hw6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            o6a o6aVar = this.g2[0];
            if (o6aVar != null) {
                w99Var.n = null;
                o6aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(h6a h6aVar, fa9 fa9Var) {
        int i;
        w99 w99Var = this.h2;
        i = ((e) w99Var).currentAccount;
        hw6.d0(i).d2(fa9Var.f);
        this.f2.a(true);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            w99Var.n = null;
            o6aVar.dismiss();
        }
    }
}
