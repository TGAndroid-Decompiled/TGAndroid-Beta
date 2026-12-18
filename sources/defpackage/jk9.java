package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class jk9 extends iia {
    public final lk9 i2;
    public final zha[] j2;
    public final mk9 k2;

    public jk9(mk9 mk9Var, mk9 mk9Var2, Activity activity, Integer num, lk9 lk9Var, zha[] zhaVarArr) {
        super(mk9Var2, activity, false, num, 2, null);
        this.k2 = mk9Var;
        this.i2 = lk9Var;
        this.j2 = zhaVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            mk9 mk9Var = this.k2;
            i = ((e) mk9Var).currentAccount;
            l47 d0 = l47.d0(i);
            d0.d2("animated_" + l);
            this.i2.a(true);
            zha zhaVar = this.j2[0];
            if (zhaVar != null) {
                mk9Var.n = null;
                zhaVar.dismiss();
            }
        }
    }

    @Override
    public final void p(rha rhaVar, vk9 vk9Var) {
        int i;
        mk9 mk9Var = this.k2;
        i = ((e) mk9Var).currentAccount;
        l47.d0(i).d2(vk9Var.f);
        this.i2.a(true);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            mk9Var.n = null;
            zhaVar.dismiss();
        }
    }
}
