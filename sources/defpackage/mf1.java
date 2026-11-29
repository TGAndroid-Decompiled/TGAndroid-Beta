package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mf1 implements i99 {
    public final vf1 a;

    public mf1(vf1 vf1Var) {
        this.a = vf1Var;
    }

    @Override
    public final void d(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof rf1;
        vf1 vf1Var = this.a;
        if (z) {
            rf1 rf1Var = (rf1) view;
            TLRPC.TL_username tL_username = rf1Var.w;
            if (tL_username != null && !rf1Var.r) {
                if (tL_username.editable && vf1Var.y == 0) {
                    vf1Var.b.A0(0);
                    vf1Var.d0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vf1Var.getResourceProvider(), vf1Var.getParentActivity());
                if (tL_username.active) {
                    i2 = 2131743287;
                } else {
                    i2 = 2131743294;
                }
                String M0 = nd6.M0(i2, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                if (tL_username.active) {
                    i3 = 2131743285;
                } else {
                    i3 = 2131743292;
                }
                ieVar.U = nd6.M0(i3, null);
                if (tL_username.active) {
                    i4 = 2131749047;
                } else {
                    i4 = 2131745049;
                }
                alertDialog$Builder.j(nd6.M0(i4, null), new ao(this, tL_username, i, view, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131752538, null), new rn0((byte) 20));
                alertDialog$Builder.o();
            }
        } else if (view instanceof pf1) {
            vf1Var.d0(true);
        }
    }
}
