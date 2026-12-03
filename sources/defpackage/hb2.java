package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hb2 implements ac9 {
    public final jb2 a;

    public hb2(jb2 jb2Var) {
        this.a = jb2Var;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        jb2 jb2Var = this.a;
        kb2 kb2Var = jb2Var.i3;
        if ((view instanceof tf1) && (tL_username = ((tf1) view).w) != null) {
            if (tL_username.editable) {
                if (kb2Var.fragmentView instanceof ScrollView) {
                    kb2Var.a.smoothScrollTo(0, kb2Var.E.getTop() - pl.M(128.0f));
                }
                kb2Var.b.requestFocus();
                pl.G3(kb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kb2Var.getResourceProvider(), jb2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743303;
            } else {
                i2 = 2131743310;
            }
            String M0 = qf6.M0(i2, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743302;
            } else {
                i3 = 2131743309;
            }
            qdVar.U = qf6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749071;
            } else {
                i4 = 2131745066;
            }
            alertDialog$Builder.j(qf6.M0(i4, null), new qe(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(qf6.M0(2131752562, null), new l32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
