package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rhc extends d6 {
    public final thc a;

    public rhc(thc thcVar) {
        this.a = thcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        fr5 fr5Var;
        thc thcVar = this.a;
        if (i == -1) {
            if (thcVar.J >= 0) {
                fr5Var = ((e) thcVar).parentLayout;
                if (fr5Var.getFragmentStack().size() == 1) {
                    thcVar.I0();
                    return;
                }
            }
            thcVar.finishFragment();
        } else if (i == 2) {
            thcVar.D0();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
            TL_account.Password password = thcVar.U;
            if (password != null && password.has_password) {
                M0 = hi6.M0(2131752561, null);
            } else {
                M0 = hi6.M0(2131752553, null);
            }
            String M02 = hi6.M0(2131752560, null);
            String M03 = hi6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new d3c(this, (byte) 4));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            thcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
            }
        }
    }
}
