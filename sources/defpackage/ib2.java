package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ib2 extends d6 {
    public final Context a;
    public final rb2 b;

    public ib2(rb2 rb2Var, Context context) {
        this.b = rb2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        rb2 rb2Var = this.b;
        if (i == -1) {
            rb2Var.finishFragment();
        } else if (i == 1) {
            tta ttaVar = rb2Var.r;
            if (ttaVar == null || !ttaVar.y.f) {
                String K = ve2.K(rb2Var.Y, false);
                if (rb2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rb2Var.getResourceProvider(), this.a);
                    if (rb2Var.b0) {
                        i2 = 2131748429;
                    } else {
                        i2 = 2131748427;
                    }
                    String M0 = jh6.M0(i2, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    if (rb2Var.b0) {
                        i3 = 2131748430;
                    } else {
                        i3 = 2131748428;
                    }
                    ceVar.U = am.V2(jh6.a0(null, null, i3, xz6.o(rb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(jh6.M0(2131751730, null), new bf1(this, (byte) 22));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    rb2Var.showDialog(ceVar);
                    return;
                }
                rb2Var.f0();
            }
        }
    }
}
