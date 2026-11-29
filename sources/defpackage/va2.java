package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class va2 implements i99 {
    public final xa2 a;

    public va2(xa2 xa2Var) {
        this.a = xa2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        xa2 xa2Var = this.a;
        ya2 ya2Var = xa2Var.i3;
        if ((view instanceof rf1) && (tL_username = ((rf1) view).w) != null) {
            if (tL_username.editable) {
                if (ya2Var.fragmentView instanceof ScrollView) {
                    ya2Var.a.smoothScrollTo(0, ya2Var.E.getTop() - hm.L(128.0f));
                }
                ya2Var.b.requestFocus();
                hm.E3(ya2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ya2Var.getResourceProvider(), xa2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743287;
            } else {
                i2 = 2131743294;
            }
            String M0 = nd6.M0(i2, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743286;
            } else {
                i3 = 2131743293;
            }
            ieVar.U = nd6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749047;
            } else {
                i4 = 2131745049;
            }
            alertDialog$Builder.j(nd6.M0(i4, null), new jf(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(nd6.M0(2131752538, null), new d32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
