package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class s69 extends y3a {
    public final u69 f2;
    public final o3a[] g2;
    public final v69 h2;

    public s69(v69 v69Var, v69 v69Var2, Activity activity, Integer num, u69 u69Var, o3a[] o3aVarArr) {
        super(v69Var2, activity, false, num, 2, null);
        this.h2 = v69Var;
        this.f2 = u69Var;
        this.g2 = o3aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            v69 v69Var = this.h2;
            i = ((e) v69Var).currentAccount;
            ot6 d0 = ot6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            o3a o3aVar = this.g2[0];
            if (o3aVar != null) {
                v69Var.n = null;
                o3aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(h3a h3aVar, e79 e79Var) {
        int i;
        v69 v69Var = this.h2;
        i = ((e) v69Var).currentAccount;
        ot6.d0(i).d2(e79Var.f);
        this.f2.a(true);
        o3a o3aVar = this.g2[0];
        if (o3aVar != null) {
            v69Var.n = null;
            o3aVar.dismiss();
        }
    }
}
