package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class dm9 extends xja {
    public final fm9 i2;
    public final oja[] j2;
    public final gm9 k2;

    public dm9(gm9 gm9Var, gm9 gm9Var2, Activity activity, Integer num, fm9 fm9Var, oja[] ojaVarArr) {
        super(gm9Var2, activity, false, num, 2, null);
        this.k2 = gm9Var;
        this.i2 = fm9Var;
        this.j2 = ojaVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            gm9 gm9Var = this.k2;
            i = ((e) gm9Var).currentAccount;
            x57 e0 = x57.e0(i);
            e0.e2("animated_" + l);
            this.i2.a(true);
            oja ojaVar = this.j2[0];
            if (ojaVar != null) {
                gm9Var.n = null;
                ojaVar.dismiss();
            }
        }
    }

    @Override
    public final void p(hja hjaVar, pm9 pm9Var) {
        int i;
        gm9 gm9Var = this.k2;
        i = ((e) gm9Var).currentAccount;
        x57.e0(i).e2(pm9Var.f);
        this.i2.a(true);
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            gm9Var.n = null;
            ojaVar.dismiss();
        }
    }
}
