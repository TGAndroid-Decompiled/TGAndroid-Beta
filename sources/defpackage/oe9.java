package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class oe9 extends qba {
    public final qe9 i2;
    public final hba[] j2;
    public final re9 k2;

    public oe9(re9 re9Var, re9 re9Var2, Activity activity, Integer num, qe9 qe9Var, hba[] hbaVarArr) {
        super(re9Var2, activity, false, num, 2, null);
        this.k2 = re9Var;
        this.i2 = qe9Var;
        this.j2 = hbaVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            re9 re9Var = this.k2;
            i = ((e) re9Var).currentAccount;
            zz6 e0 = zz6.e0(i);
            e0.e2("animated_" + l);
            this.i2.a(true);
            hba hbaVar = this.j2[0];
            if (hbaVar != null) {
                re9Var.n = null;
                hbaVar.dismiss();
            }
        }
    }

    @Override
    public final void p(aba abaVar, af9 af9Var) {
        int i;
        re9 re9Var = this.k2;
        i = ((e) re9Var).currentAccount;
        zz6.e0(i).e2(af9Var.f);
        this.i2.a(true);
        hba hbaVar = this.j2[0];
        if (hbaVar != null) {
            re9Var.n = null;
            hbaVar.dismiss();
        }
    }
}
