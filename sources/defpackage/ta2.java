package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ta2 implements ib9 {
    public final va2 a;

    public ta2(va2 va2Var) {
        this.a = va2Var;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        va2 va2Var = this.a;
        wa2 wa2Var = va2Var.i3;
        if ((view instanceof ff1) && (tL_username = ((ff1) view).w) != null) {
            if (tL_username.editable) {
                if (wa2Var.fragmentView instanceof ScrollView) {
                    wa2Var.a.smoothScrollTo(0, wa2Var.E.getTop() - gl.M(128.0f));
                }
                wa2Var.b.requestFocus();
                gl.F3(wa2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wa2Var.getResourceProvider(), va2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743309;
            } else {
                i2 = 2131743316;
            }
            String M0 = ue6.M0(i2, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743308;
            } else {
                i3 = 2131743315;
            }
            hdVar.U = ue6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749071;
            } else {
                i4 = 2131745071;
            }
            alertDialog$Builder.j(ue6.M0(i4, null), new he(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(ue6.M0(2131752562, null), new x22((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
