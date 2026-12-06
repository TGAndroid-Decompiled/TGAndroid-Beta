package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class kb9 extends r8a {
    public final mb9 f2;
    public final h8a[] g2;
    public final nb9 h2;

    public kb9(nb9 nb9Var, nb9 nb9Var2, Activity activity, Integer num, mb9 mb9Var, h8a[] h8aVarArr) {
        super(nb9Var2, activity, false, num, 2, null);
        this.h2 = nb9Var;
        this.f2 = mb9Var;
        this.g2 = h8aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            nb9 nb9Var = this.h2;
            i = ((e) nb9Var).currentAccount;
            yw6 d0 = yw6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            h8a h8aVar = this.g2[0];
            if (h8aVar != null) {
                nb9Var.n = null;
                h8aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(a8a a8aVar, wb9 wb9Var) {
        int i;
        nb9 nb9Var = this.h2;
        i = ((e) nb9Var).currentAccount;
        yw6.d0(i).d2(wb9Var.f);
        this.f2.a(true);
        h8a h8aVar = this.g2[0];
        if (h8aVar != null) {
            nb9Var.n = null;
            h8aVar.dismiss();
        }
    }
}
