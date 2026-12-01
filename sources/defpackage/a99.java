package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class a99 extends h6a {
    public final c99 f2;
    public final x5a[] g2;
    public final d99 h2;

    public a99(d99 d99Var, d99 d99Var2, Activity activity, Integer num, c99 c99Var, x5a[] x5aVarArr) {
        super(d99Var2, activity, false, num, 2, null);
        this.h2 = d99Var;
        this.f2 = c99Var;
        this.g2 = x5aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            d99 d99Var = this.h2;
            i = ((e) d99Var).currentAccount;
            ov6 d0 = ov6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            x5a x5aVar = this.g2[0];
            if (x5aVar != null) {
                d99Var.n = null;
                x5aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(q5a q5aVar, m99 m99Var) {
        int i;
        d99 d99Var = this.h2;
        i = ((e) d99Var).currentAccount;
        ov6.d0(i).d2(m99Var.f);
        this.f2.a(true);
        x5a x5aVar = this.g2[0];
        if (x5aVar != null) {
            d99Var.n = null;
            x5aVar.dismiss();
        }
    }
}
