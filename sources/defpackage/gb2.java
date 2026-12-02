package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gb2 implements ac9 {
    public final ib2 a;

    public gb2(ib2 ib2Var) {
        this.a = ib2Var;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        ib2 ib2Var = this.a;
        jb2 jb2Var = ib2Var.i3;
        if ((view instanceof sf1) && (tL_username = ((sf1) view).w) != null) {
            if (tL_username.editable) {
                if (jb2Var.fragmentView instanceof ScrollView) {
                    jb2Var.a.smoothScrollTo(0, jb2Var.E.getTop() - ol.M(128.0f));
                }
                jb2Var.b.requestFocus();
                ol.F3(jb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), ib2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743305;
            } else {
                i2 = 2131743312;
            }
            String M0 = pf6.M0(i2, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743304;
            } else {
                i3 = 2131743311;
            }
            pdVar.U = pf6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749071;
            } else {
                i4 = 2131745068;
            }
            alertDialog$Builder.j(pf6.M0(i4, null), new pe(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(pf6.M0(2131752562, null), new k32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
