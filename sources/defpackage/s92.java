package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class s92 extends d6 {
    public final Context a;
    public final ba2 b;

    public s92(ba2 ba2Var, Context context) {
        this.b = ba2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ba2 ba2Var = this.b;
        if (i == -1) {
            ba2Var.finishFragment();
        } else if (i == 1) {
            yna ynaVar = ba2Var.r;
            if (ynaVar == null || !ynaVar.y.f) {
                String K = fd2.K(ba2Var.Y, false);
                if (ba2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ba2Var.getResourceProvider(), this.a);
                    if (ba2Var.b0) {
                        i2 = 2131748448;
                    } else {
                        i2 = 2131748446;
                    }
                    String M0 = sc6.M0(i2, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    if (ba2Var.b0) {
                        i3 = 2131748449;
                    } else {
                        i3 = 2131748447;
                    }
                    hdVar.U = gl.T2(sc6.a0(null, null, i3, uv6.o(ba2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(sc6.M0(2131751728, null), new td1(this, (byte) 22));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    ba2Var.showDialog(hdVar);
                    return;
                }
                ba2Var.c0();
            }
        }
    }
}
