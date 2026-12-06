package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lb2 implements qd9 {
    public final nb2 a;

    public lb2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        nb2 nb2Var = this.a;
        ob2 ob2Var = nb2Var.j3;
        if ((view instanceof yf1) && (tL_username = ((yf1) view).w) != null) {
            if (tL_username.editable) {
                if (ob2Var.fragmentView instanceof ScrollView) {
                    ob2Var.a.smoothScrollTo(0, ob2Var.E.getTop() - ul.M(128.0f));
                }
                ob2Var.b.requestFocus();
                ul.G3(ob2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), nb2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743261;
            } else {
                i2 = 2131743268;
            }
            String M0 = fg6.M0(i2, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743260;
            } else {
                i3 = 2131743267;
            }
            wdVar.U = fg6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749072;
            } else {
                i4 = 2131745026;
            }
            alertDialog$Builder.j(fg6.M0(i4, null), new we(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(fg6.M0(2131752563, null), new p32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
