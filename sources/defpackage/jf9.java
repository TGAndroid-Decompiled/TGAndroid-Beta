package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jf9 extends jca {
    public final lf9 f2;
    public final zba[] g2;
    public final mf9 h2;

    public jf9(mf9 mf9Var, mf9 mf9Var2, Activity activity, Integer num, lf9 lf9Var, zba[] zbaVarArr) {
        super(mf9Var2, activity, false, num, 2, null);
        this.h2 = mf9Var;
        this.f2 = lf9Var;
        this.g2 = zbaVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            mf9 mf9Var = this.h2;
            i = ((e) mf9Var).currentAccount;
            uz6 e0 = uz6.e0(i);
            e0.e2("animated_" + l);
            this.f2.a(true);
            zba zbaVar = this.g2[0];
            if (zbaVar != null) {
                mf9Var.n = null;
                zbaVar.dismiss();
            }
        }
    }

    @Override
    public final void p(sba sbaVar, vf9 vf9Var) {
        int i;
        mf9 mf9Var = this.h2;
        i = ((e) mf9Var).currentAccount;
        uz6.e0(i).e2(vf9Var.f);
        this.f2.a(true);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            mf9Var.n = null;
            zbaVar.dismiss();
        }
    }
}
