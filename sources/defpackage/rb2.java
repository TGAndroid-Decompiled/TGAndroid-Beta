package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rb2 implements of9 {
    public final tb2 a;

    public rb2(tb2 tb2Var) {
        this.a = tb2Var;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        tb2 tb2Var = this.a;
        ub2 ub2Var = tb2Var.j3;
        if ((view instanceof eg1) && (tL_username = ((eg1) view).w) != null) {
            if (tL_username.editable) {
                if (ub2Var.fragmentView instanceof ScrollView) {
                    ub2Var.a.smoothScrollTo(0, ub2Var.E.getTop() - bm.M(128.0f));
                }
                ub2Var.b.requestFocus();
                bm.H3(ub2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ub2Var.getResourceProvider(), tb2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743222;
            } else {
                i2 = 2131743229;
            }
            String M0 = fi6.M0(i2, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743221;
            } else {
                i3 = 2131743228;
            }
            deVar.U = fi6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749046;
            } else {
                i4 = 2131744987;
            }
            alertDialog$Builder.j(fi6.M0(i4, null), new cf(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(fi6.M0(2131752564, null), new p32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
