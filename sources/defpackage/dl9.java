package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class dl9 extends xia {
    public final fl9 i2;
    public final oia[] j2;
    public final gl9 k2;

    public dl9(gl9 gl9Var, gl9 gl9Var2, Activity activity, Integer num, fl9 fl9Var, oia[] oiaVarArr) {
        super(gl9Var2, activity, false, num, 2, null);
        this.k2 = gl9Var;
        this.i2 = fl9Var;
        this.j2 = oiaVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            gl9 gl9Var = this.k2;
            i = ((e) gl9Var).currentAccount;
            i57 e0 = i57.e0(i);
            e0.e2("animated_" + l);
            this.i2.a(true);
            oia oiaVar = this.j2[0];
            if (oiaVar != null) {
                gl9Var.n = null;
                oiaVar.dismiss();
            }
        }
    }

    @Override
    public final void p(gia giaVar, pl9 pl9Var) {
        int i;
        gl9 gl9Var = this.k2;
        i = ((e) gl9Var).currentAccount;
        i57.e0(i).e2(pl9Var.f);
        this.i2.a(true);
        oia oiaVar = this.j2[0];
        if (oiaVar != null) {
            gl9Var.n = null;
            oiaVar.dismiss();
        }
    }
}
