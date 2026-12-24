package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pd2 extends d6 {
    public final Context a;
    public final yd2 b;

    public pd2(yd2 yd2Var, Context context) {
        this.b = yd2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        yd2 yd2Var = this.b;
        if (i == -1) {
            yd2Var.finishFragment();
        } else if (i == 1) {
            y4b y4bVar = yd2Var.r;
            if (y4bVar == null || !y4bVar.y.f) {
                String K = hh2.K(yd2Var.b0, false);
                if (yd2Var.Z && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yd2Var.getResourceProvider(), this.a);
                    if (yd2Var.e0) {
                        i2 = 2131748338;
                    } else {
                        i2 = 2131748336;
                    }
                    String M0 = xo6.M0(i2, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    if (yd2Var.e0) {
                        i3 = 2131748339;
                    } else {
                        i3 = 2131748337;
                    }
                    efVar.X = cn.W2(xo6.a0(null, null, i3, yz6.o(yd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(xo6.M0(2131751694, null), new af1(this, (byte) 24));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    yd2Var.showDialog(efVar);
                    return;
                }
                yd2Var.m0();
            }
        }
    }
}
