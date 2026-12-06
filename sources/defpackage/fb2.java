package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fb2 extends d6 {
    public final Context a;
    public final ob2 b;

    public fb2(ob2 ob2Var, Context context) {
        this.b = ob2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ob2 ob2Var = this.b;
        if (i == -1) {
            ob2Var.finishFragment();
        } else if (i == 1) {
            dta dtaVar = ob2Var.r;
            if (dtaVar == null || !dtaVar.y.f) {
                String K = se2.K(ob2Var.Y, false);
                if (ob2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), this.a);
                    if (ob2Var.b0) {
                        i2 = 2131748446;
                    } else {
                        i2 = 2131748444;
                    }
                    String M0 = fg6.M0(i2, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    if (ob2Var.b0) {
                        i3 = 2131748447;
                    } else {
                        i3 = 2131748445;
                    }
                    wdVar.U = ul.U2(fg6.a0(null, null, i3, ez6.o(ob2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(fg6.M0(2131751729, null), new gf1(this, (byte) 21));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    ob2Var.showDialog(wdVar);
                    return;
                }
                ob2Var.e0();
            }
        }
    }
}
