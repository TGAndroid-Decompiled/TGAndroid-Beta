package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ud2 implements in9 {
    public final wd2 a;

    public ud2(wd2 wd2Var) {
        this.a = wd2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        wd2 wd2Var = this.a;
        xd2 xd2Var = wd2Var.l3;
        if ((view instanceof uh1) && (tL_username = ((uh1) view).w) != null) {
            if (tL_username.editable) {
                if (xd2Var.fragmentView instanceof ScrollView) {
                    xd2Var.a.smoothScrollTo(0, xd2Var.H.getTop() - cn.M(128.0f));
                }
                xd2Var.b.requestFocus();
                cn.I3(xd2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xd2Var.getResourceProvider(), wd2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743113;
            } else {
                i2 = 2131743120;
            }
            String M0 = uo6.M0(i2, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (tL_username.active) {
                i3 = 2131743112;
            } else {
                i3 = 2131743119;
            }
            efVar.X = uo6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131748967;
            } else {
                i4 = 2131744909;
            }
            alertDialog$Builder.j(uo6.M0(i4, null), new eg(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(uo6.M0(2131752532, null), new zz1((byte) 12));
            alertDialog$Builder.o();
        }
    }
}
