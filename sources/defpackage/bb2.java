package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bb2 extends d6 {
    public final Context a;
    public final kb2 b;

    public bb2(kb2 kb2Var, Context context) {
        this.b = kb2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        kb2 kb2Var = this.b;
        if (i == -1) {
            kb2Var.finishFragment();
        } else if (i == 1) {
            era eraVar = kb2Var.r;
            if (eraVar == null || !eraVar.y.f) {
                String K = oe2.K(kb2Var.Y, false);
                if (kb2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb2Var.getResourceProvider(), this.a);
                    if (kb2Var.b0) {
                        i2 = 2131748445;
                    } else {
                        i2 = 2131748443;
                    }
                    String M0 = qf6.M0(i2, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    if (kb2Var.b0) {
                        i3 = 2131748446;
                    } else {
                        i3 = 2131748444;
                    }
                    qdVar.U = pl.U2(qf6.a0(null, null, i3, x07.o(kb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(qf6.M0(2131751728, null), new se1(this, (byte) 22));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    kb2Var.showDialog(qdVar);
                    return;
                }
                kb2Var.e0();
            }
        }
    }
}
