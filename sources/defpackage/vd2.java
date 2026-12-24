package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vd2 implements io9 {
    public final xd2 a;

    public vd2(xd2 xd2Var) {
        this.a = xd2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        xd2 xd2Var = this.a;
        yd2 yd2Var = xd2Var.l3;
        if ((view instanceof wh1) && (tL_username = ((wh1) view).w) != null) {
            if (tL_username.editable) {
                if (yd2Var.fragmentView instanceof ScrollView) {
                    yd2Var.a.smoothScrollTo(0, yd2Var.H.getTop() - cn.M(128.0f));
                }
                yd2Var.b.requestFocus();
                cn.I3(yd2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yd2Var.getResourceProvider(), xd2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743110;
            } else {
                i2 = 2131743117;
            }
            String M0 = xo6.M0(i2, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (tL_username.active) {
                i3 = 2131743109;
            } else {
                i3 = 2131743116;
            }
            efVar.X = xo6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131748964;
            } else {
                i4 = 2131744906;
            }
            alertDialog$Builder.j(xo6.M0(i4, null), new eg(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(xo6.M0(2131752532, null), new b02((byte) 12));
            alertDialog$Builder.o();
        }
    }
}
