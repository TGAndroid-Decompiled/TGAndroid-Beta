package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class pc9 extends m9a {
    public final rc9 f2;
    public final c9a[] g2;
    public final sc9 h2;

    public pc9(sc9 sc9Var, sc9 sc9Var2, Activity activity, Integer num, rc9 rc9Var, c9a[] c9aVarArr) {
        super(sc9Var2, activity, false, num, 2, null);
        this.h2 = sc9Var;
        this.f2 = rc9Var;
        this.g2 = c9aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            sc9 sc9Var = this.h2;
            i = ((e) sc9Var).currentAccount;
            dy6 d0 = dy6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            c9a c9aVar = this.g2[0];
            if (c9aVar != null) {
                sc9Var.n = null;
                c9aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(u8a u8aVar, bd9 bd9Var) {
        int i;
        sc9 sc9Var = this.h2;
        i = ((e) sc9Var).currentAccount;
        dy6.d0(i).d2(bd9Var.f);
        this.f2.a(true);
        c9a c9aVar = this.g2[0];
        if (c9aVar != null) {
            sc9Var.n = null;
            c9aVar.dismiss();
        }
    }
}
