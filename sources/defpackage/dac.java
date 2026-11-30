package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class dac extends d6 {
    public final gac a;

    public dac(gac gacVar) {
        this.a = gacVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        vl5 vl5Var;
        gac gacVar = this.a;
        if (i == -1) {
            if (gacVar.H >= 0) {
                vl5Var = ((e) gacVar).parentLayout;
                if (vl5Var.getFragmentStack().size() == 1) {
                    gacVar.M0();
                    return;
                }
            }
            gacVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
            TL_account.Password password = gacVar.V;
            if (password != null && password.has_password) {
                M0 = sc6.M0(2131752559, null);
            } else {
                M0 = sc6.M0(2131752551, null);
            }
            String M02 = sc6.M0(2131752558, null);
            String M03 = sc6.M0(2131754946, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new lvb(this, (byte) 4));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            gacVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }
}
