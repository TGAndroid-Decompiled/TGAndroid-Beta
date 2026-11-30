package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class t92 extends d6 {
    public final Context a;
    public final ca2 b;

    public t92(ca2 ca2Var, Context context) {
        this.b = ca2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ca2 ca2Var = this.b;
        if (i == -1) {
            ca2Var.finishFragment();
        } else if (i == 1) {
            fpa fpaVar = ca2Var.r;
            if (fpaVar == null || !fpaVar.y.f) {
                String K = gd2.K(ca2Var.Y, false);
                if (ca2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ca2Var.getResourceProvider(), this.a);
                    if (ca2Var.b0) {
                        i2 = 2131748448;
                    } else {
                        i2 = 2131748446;
                    }
                    String M0 = xd6.M0(i2, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    if (ca2Var.b0) {
                        i3 = 2131748449;
                    } else {
                        i3 = 2131748447;
                    }
                    idVar.U = hl.T2(xd6.a0(null, null, i3, uv6.p(ca2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(xd6.M0(2131751728, null), new ce1(this, (byte) 21));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    ca2Var.showDialog(idVar);
                    return;
                }
                ca2Var.d0();
            }
        }
    }
}
