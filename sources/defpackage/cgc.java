package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class cgc extends d6 {
    public final fgc a;

    public cgc(fgc fgcVar) {
        this.a = fgcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        jq5 jq5Var;
        fgc fgcVar = this.a;
        if (i == -1) {
            if (fgcVar.H >= 0) {
                jq5Var = ((e) fgcVar).parentLayout;
                if (jq5Var.getFragmentStack().size() == 1) {
                    fgcVar.N0();
                    return;
                }
            }
            fgcVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
            TL_account.Password password = fgcVar.V;
            if (password != null && password.has_password) {
                M0 = kh6.M0(2131752560, null);
            } else {
                M0 = kh6.M0(2131752552, null);
            }
            String M02 = kh6.M0(2131752559, null);
            String M03 = kh6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new j1c(this, (byte) 4));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            fgcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        }
    }
}
