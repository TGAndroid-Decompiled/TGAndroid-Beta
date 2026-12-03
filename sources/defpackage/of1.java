package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class of1 implements ac9 {
    public final xf1 a;

    public of1(xf1 xf1Var) {
        this.a = xf1Var;
    }

    @Override
    public final void c(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof tf1;
        xf1 xf1Var = this.a;
        if (z) {
            tf1 tf1Var = (tf1) view;
            TLRPC.TL_username tL_username = tf1Var.w;
            if (tL_username != null && !tf1Var.r) {
                if (tL_username.editable && xf1Var.y == 0) {
                    xf1Var.b.C0(0);
                    xf1Var.d0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xf1Var.getResourceProvider(), xf1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743302;
                } else {
                    i2 = 2131743309;
                }
                String M0 = qf6.M0(i2, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743300;
                } else {
                    i3 = 2131743307;
                }
                qdVar.U = qf6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749071;
                } else {
                    i4 = 2131745065;
                }
                alertDialog$Builder.j(qf6.M0(i4, null), new nn(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(qf6.M0(2131752562, null), new pn0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof rf1) {
            xf1Var.d0(true);
        }
    }
}
