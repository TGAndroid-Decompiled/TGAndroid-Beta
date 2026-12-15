package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lb2 extends d6 {
    public final Context a;
    public final ub2 b;

    public lb2(ub2 ub2Var, Context context) {
        this.b = ub2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ub2 ub2Var = this.b;
        if (i == -1) {
            ub2Var.finishFragment();
        } else if (i == 1) {
            bva bvaVar = ub2Var.r;
            if (bvaVar == null || !bvaVar.y.f) {
                String K = bf2.K(ub2Var.Y, false);
                if (ub2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ub2Var.getResourceProvider(), this.a);
                    if (ub2Var.b0) {
                        i2 = 2131748420;
                    } else {
                        i2 = 2131748418;
                    }
                    String M0 = fi6.M0(i2, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    if (ub2Var.b0) {
                        i3 = 2131748421;
                    } else {
                        i3 = 2131748419;
                    }
                    deVar.U = bm.V2(fi6.a0(null, null, i3, a37.o(ub2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(fi6.M0(2131751730, null), new ff1(this, (byte) 21));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    ub2Var.showDialog(deVar);
                    return;
                }
                ub2Var.f0();
            }
        }
    }
}
