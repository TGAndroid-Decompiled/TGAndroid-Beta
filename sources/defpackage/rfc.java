package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rfc extends d6 {
    public final tfc a;

    public rfc(tfc tfcVar) {
        this.a = tfcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        iq5 iq5Var;
        tfc tfcVar = this.a;
        if (i == -1) {
            if (tfcVar.J >= 0) {
                iq5Var = ((e) tfcVar).parentLayout;
                if (iq5Var.getFragmentStack().size() == 1) {
                    tfcVar.I0();
                    return;
                }
            }
            tfcVar.finishFragment();
        } else if (i == 2) {
            tfcVar.D0();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
            TL_account.Password password = tfcVar.U;
            if (password != null && password.has_password) {
                M0 = jh6.M0(2131752561, null);
            } else {
                M0 = jh6.M0(2131752553, null);
            }
            String M02 = jh6.M0(2131752560, null);
            String M03 = jh6.M0(2131754946, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.U = M0;
            ceVar.S = M02;
            alertDialog$Builder.j(M03, new cyb(this, (byte) 5));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            tfcVar.showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }
}
