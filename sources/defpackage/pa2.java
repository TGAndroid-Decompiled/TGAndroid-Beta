package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pa2 extends d6 {
    public final Context a;
    public final ya2 b;

    public pa2(ya2 ya2Var, Context context) {
        this.b = ya2Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ya2 ya2Var = this.b;
        if (i == -1) {
            ya2Var.finishFragment();
        } else if (i == 1) {
            hoa hoaVar = ya2Var.r;
            if (hoaVar == null || !hoaVar.y.f) {
                String K = de2.K(ya2Var.Y, false);
                if (ya2Var.W && !TextUtils.isEmpty(K)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ya2Var.getResourceProvider(), this.a);
                    if (ya2Var.b0) {
                        i2 = 2131748424;
                    } else {
                        i2 = 2131748422;
                    }
                    String M0 = nd6.M0(i2, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    if (ya2Var.b0) {
                        i3 = 2131748425;
                    } else {
                        i3 = 2131748423;
                    }
                    ieVar.U = hm.S2(nd6.a0(null, null, i3, ow6.o(ya2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                    alertDialog$Builder.j(nd6.M0(2131751704, null), new yc1(this, (byte) 24));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    ya2Var.showDialog(ieVar);
                    return;
                }
                ya2Var.e0();
            }
        }
    }
}
