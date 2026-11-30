package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kbc extends d6 {
    public final nbc a;

    public kbc(nbc nbcVar) {
        this.a = nbcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        zm5 zm5Var;
        nbc nbcVar = this.a;
        if (i == -1) {
            if (nbcVar.H >= 0) {
                zm5Var = ((e) nbcVar).parentLayout;
                if (zm5Var.getFragmentStack().size() == 1) {
                    nbcVar.M0();
                    return;
                }
            }
            nbcVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nbcVar.getParentActivity());
            TL_account.Password password = nbcVar.V;
            if (password != null && password.has_password) {
                M0 = xd6.M0(2131752559, null);
            } else {
                M0 = xd6.M0(2131752551, null);
            }
            String M02 = xd6.M0(2131752558, null);
            String M03 = xd6.M0(2131754946, null);
            id idVar = alertDialog$Builder.a;
            idVar.U = M0;
            idVar.S = M02;
            alertDialog$Builder.j(M03, new dxb(this, (byte) 3));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            nbcVar.showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }
}
