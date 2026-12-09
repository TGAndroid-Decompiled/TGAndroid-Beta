package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kb2 extends d6 {
    public final Context a;
    public final tb2 b;

    public kb2(tb2 tb2Var, Context context) {
        this.b = tb2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        tb2 tb2Var = this.b;
        if (i == -1) {
            tb2Var.finishFragment();
        } else if (i == 1) {
            aua auaVar = tb2Var.r;
            if (auaVar == null || !auaVar.y.f) {
                String K = we2.K(tb2Var.Y, false);
                if (tb2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), this.a);
                    if (tb2Var.b0) {
                        i2 = 2131748437;
                    } else {
                        i2 = 2131748435;
                    }
                    String M0 = kh6.M0(i2, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    if (tb2Var.b0) {
                        i3 = 2131748438;
                    } else {
                        i3 = 2131748436;
                    }
                    deVar.U = bm.V2(kh6.a0(null, null, i3, j07.o(tb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(kh6.M0(2131751729, null), new cf1(this, (byte) 22));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    tb2Var.showDialog(deVar);
                    return;
                }
                tb2Var.e0();
            }
        }
    }
}
