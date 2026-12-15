package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class md9 extends naa {
    public final od9 f2;
    public final caa[] g2;
    public final pd9 h2;

    public md9(pd9 pd9Var, pd9 pd9Var2, Activity activity, Integer num, od9 od9Var, caa[] caaVarArr) {
        super(pd9Var2, activity, false, num, 2, null);
        this.h2 = pd9Var;
        this.f2 = od9Var;
        this.g2 = caaVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            pd9 pd9Var = this.h2;
            i = ((e) pd9Var).currentAccount;
            qy6 d0 = qy6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            caa caaVar = this.g2[0];
            if (caaVar != null) {
                pd9Var.n = null;
                caaVar.dismiss();
            }
        }
    }

    @Override
    public final void q(v9a v9aVar, yd9 yd9Var) {
        int i;
        pd9 pd9Var = this.h2;
        i = ((e) pd9Var).currentAccount;
        qy6.d0(i).d2(yd9Var.f);
        this.f2.a(true);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            pd9Var.n = null;
            caaVar.dismiss();
        }
    }
}
