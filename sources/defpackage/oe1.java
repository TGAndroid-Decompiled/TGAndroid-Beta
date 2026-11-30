package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oe1 implements z89 {
    public final xe1 a;

    public oe1(xe1 xe1Var) {
        this.a = xe1Var;
    }

    @Override
    public final void e(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof te1;
        xe1 xe1Var = this.a;
        if (z) {
            te1 te1Var = (te1) view;
            TLRPC.TL_username tL_username = te1Var.w;
            if (tL_username != null && !te1Var.r) {
                if (tL_username.editable && xe1Var.y == 0) {
                    xe1Var.b.B0(0);
                    xe1Var.b0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xe1Var.getResourceProvider(), xe1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743311;
                } else {
                    i2 = 2131743318;
                }
                String M0 = sc6.M0(i2, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743309;
                } else {
                    i3 = 2131743316;
                }
                hdVar.U = sc6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749071;
                } else {
                    i4 = 2131745073;
                }
                alertDialog$Builder.j(sc6.M0(i4, null), new zm(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(sc6.M0(2131752562, null), new rm0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof re1) {
            xe1Var.b0(true);
        }
    }
}
