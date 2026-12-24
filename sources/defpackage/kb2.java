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
            gxa gxaVar = tb2Var.r;
            if (gxaVar == null || !gxaVar.y.f) {
                String K = bf2.K(tb2Var.Y, false);
                if (tb2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), this.a);
                    if (tb2Var.b0) {
                        i2 = 2131748371;
                    } else {
                        i2 = 2131748369;
                    }
                    String M0 = wi6.M0(i2, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    if (tb2Var.b0) {
                        i3 = 2131748372;
                    } else {
                        i3 = 2131748370;
                    }
                    deVar.U = bm.W2(wi6.a0(null, null, i3, j47.o(tb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(wi6.M0(2131751727, null), new bf1(this, (byte) 22));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    tb2Var.showDialog(deVar);
                    return;
                }
                tb2Var.f0();
            }
        }
    }
}
