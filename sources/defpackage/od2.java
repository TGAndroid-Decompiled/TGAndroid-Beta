package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class od2 extends d6 {
    public final Context a;
    public final xd2 b;

    public od2(xd2 xd2Var, Context context) {
        this.b = xd2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        xd2 xd2Var = this.b;
        if (i == -1) {
            xd2Var.finishFragment();
        } else if (i == 1) {
            y3b y3bVar = xd2Var.r;
            if (y3bVar == null || !y3bVar.y.f) {
                String K = fh2.K(xd2Var.b0, false);
                if (xd2Var.Z && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xd2Var.getResourceProvider(), this.a);
                    if (xd2Var.e0) {
                        i2 = 2131748341;
                    } else {
                        i2 = 2131748339;
                    }
                    String M0 = uo6.M0(i2, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    if (xd2Var.e0) {
                        i3 = 2131748342;
                    } else {
                        i3 = 2131748340;
                    }
                    efVar.X = cn.W2(uo6.a0(null, null, i3, jz6.p(xd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(uo6.M0(2131751694, null), new ye1(this, (byte) 24));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    xd2Var.showDialog(efVar);
                    return;
                }
                xd2Var.m0();
            }
        }
    }
}
