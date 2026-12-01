package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class mcc extends d6 {
    public final pcc a;

    public mcc(pcc pccVar) {
        this.a = pccVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        wn5 wn5Var;
        pcc pccVar = this.a;
        if (i == -1) {
            if (pccVar.H >= 0) {
                wn5Var = ((e) pccVar).parentLayout;
                if (wn5Var.getFragmentStack().size() == 1) {
                    pccVar.M0();
                    return;
                }
            }
            pccVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pccVar.getParentActivity());
            TL_account.Password password = pccVar.V;
            if (password != null && password.has_password) {
                M0 = ue6.M0(2131752559, null);
            } else {
                M0 = ue6.M0(2131752551, null);
            }
            String M02 = ue6.M0(2131752558, null);
            String M03 = ue6.M0(2131754946, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new vxb(this, (byte) 4));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            pccVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, null);
            }
        }
    }
}
