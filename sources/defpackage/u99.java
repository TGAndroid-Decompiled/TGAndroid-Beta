package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class u99 extends y6a {
    public final w99 f2;
    public final o6a[] g2;
    public final x99 h2;

    public u99(x99 x99Var, x99 x99Var2, Activity activity, Integer num, w99 w99Var, o6a[] o6aVarArr) {
        super(x99Var2, activity, false, num, 2, null);
        this.h2 = x99Var;
        this.f2 = w99Var;
        this.g2 = o6aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            x99 x99Var = this.h2;
            i = ((e) x99Var).currentAccount;
            iw6 d0 = iw6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            o6a o6aVar = this.g2[0];
            if (o6aVar != null) {
                x99Var.n = null;
                o6aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(h6a h6aVar, ga9 ga9Var) {
        int i;
        x99 x99Var = this.h2;
        i = ((e) x99Var).currentAccount;
        iw6.d0(i).d2(ga9Var.f);
        this.f2.a(true);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            x99Var.n = null;
            o6aVar.dismiss();
        }
    }
}
