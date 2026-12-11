package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ob2 implements me9 {
    public final qb2 a;

    public ob2(qb2 qb2Var) {
        this.a = qb2Var;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        int i2;
        int i3;
        int i4;
        qb2 qb2Var = this.a;
        rb2 rb2Var = qb2Var.j3;
        if ((view instanceof ag1) && (tL_username = ((ag1) view).w) != null) {
            if (tL_username.editable) {
                if (rb2Var.fragmentView instanceof ScrollView) {
                    rb2Var.a.smoothScrollTo(0, rb2Var.E.getTop() - am.M(128.0f));
                }
                rb2Var.b.requestFocus();
                am.H3(rb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rb2Var.getResourceProvider(), qb2Var.getContext());
            if (tL_username.active) {
                i2 = 2131743238;
            } else {
                i2 = 2131743245;
            }
            String M0 = jh6.M0(i2, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            if (tL_username.active) {
                i3 = 2131743237;
            } else {
                i3 = 2131743244;
            }
            ceVar.U = jh6.M0(i3, null);
            if (tL_username.active) {
                i4 = 2131749055;
            } else {
                i4 = 2131745003;
            }
            alertDialog$Builder.j(jh6.M0(i4, null), new bf(this, tL_username, view, (byte) 27));
            alertDialog$Builder.g(jh6.M0(2131752564, null), new p32((byte) 9));
            alertDialog$Builder.o();
        }
    }
}
