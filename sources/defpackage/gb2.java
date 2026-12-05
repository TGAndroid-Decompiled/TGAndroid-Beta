package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gb2 implements hd9 {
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
                    jb2Var.a.smoothScrollTo(0, jb2Var.E.getTop() - pl.M(128.0f));
                }
                jb2Var.b.requestFocus();
                pl.G3(jb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), ib2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743260;
            } else {
                i2 = 2131743267;
            }
            String M0 = ag6.M0(i2, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743259;
            } else {
                i3 = 2131743266;
            }
            qdVar.U = ag6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749071;
            } else {
                i4 = 2131745025;
            }
            alertDialog$Builder.j(ag6.M0(i4, null), new qe(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(ag6.M0(2131752562, null), new k32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
