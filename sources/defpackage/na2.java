package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class na2 extends d6 {
    public final Context a;
    public final wa2 b;

    public na2(wa2 wa2Var, Context context) {
        this.b = wa2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        wa2 wa2Var = this.b;
        if (i == -1) {
            wa2Var.finishFragment();
        } else if (i == 1) {
            oqa oqaVar = wa2Var.r;
            if (oqaVar == null || !oqaVar.y.f) {
                String K = ae2.K(wa2Var.Y, false);
                if (wa2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wa2Var.getResourceProvider(), this.a);
                    if (wa2Var.b0) {
                        i2 = 2131748448;
                    } else {
                        i2 = 2131748446;
                    }
                    String M0 = ue6.M0(i2, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    if (wa2Var.b0) {
                        i3 = 2131748449;
                    } else {
                        i3 = 2131748447;
                    }
                    hdVar.U = gl.T2(ue6.a0(null, null, i3, rw6.p(wa2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(ue6.M0(2131751728, null), new fe1(this, (byte) 22));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    wa2Var.showDialog(hdVar);
                    return;
                }
                wa2Var.e0();
            }
        }
    }
}
