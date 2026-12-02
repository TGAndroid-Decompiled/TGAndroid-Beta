package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class mdc extends d6 {
    public final pdc a;

    public mdc(pdc pdcVar) {
        this.a = pdcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        ro5 ro5Var;
        pdc pdcVar = this.a;
        if (i == -1) {
            if (pdcVar.H >= 0) {
                ro5Var = ((e) pdcVar).parentLayout;
                if (ro5Var.getFragmentStack().size() == 1) {
                    pdcVar.N0();
                    return;
                }
            }
            pdcVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
            TL_account.Password password = pdcVar.V;
            if (password != null && password.has_password) {
                M0 = pf6.M0(2131752559, null);
            } else {
                M0 = pf6.M0(2131752551, null);
            }
            String M02 = pf6.M0(2131752558, null);
            String M03 = pf6.M0(2131754946, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = M0;
            pdVar.S = M02;
            alertDialog$Builder.j(M03, new ezb(this, (byte) 3));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            pdcVar.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, null);
            }
        }
    }
}
