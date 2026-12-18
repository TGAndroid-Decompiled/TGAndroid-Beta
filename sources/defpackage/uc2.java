package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uc2 implements pm9 {
    public final wc2 a;

    public uc2(wc2 wc2Var) {
        this.a = wc2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        wc2 wc2Var = this.a;
        xc2 xc2Var = wc2Var.m3;
        if ((view instanceof yg1) && (tL_username = ((yg1) view).w) != null) {
            if (tL_username.editable) {
                if (xc2Var.fragmentView instanceof ScrollView) {
                    xc2Var.a.smoothScrollTo(0, xc2Var.H.getTop() - cm.M(128.0f));
                }
                xc2Var.b.requestFocus();
                cm.H3(xc2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xc2Var.getResourceProvider(), wc2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743186;
            } else {
                i2 = 2131743193;
            }
            String M0 = on6.M0(i2, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (tL_username.active) {
                i3 = 2131743185;
            } else {
                i3 = 2131743192;
            }
            eeVar.X = on6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749010;
            } else {
                i4 = 2131744951;
            }
            alertDialog$Builder.j(on6.M0(i4, null), new df(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(on6.M0(2131752564, null), new dz1((byte) 12));
            alertDialog$Builder.o();
        }
    }
}
