package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ssc extends d6 {
    public final usc a;

    public ssc(usc uscVar) {
        this.a = uscVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        hx5 hx5Var;
        usc uscVar = this.a;
        if (i == -1) {
            if (uscVar.M >= 0) {
                hx5Var = ((e) uscVar).parentLayout;
                if (hx5Var.getFragmentStack().size() == 1) {
                    uscVar.P0();
                    return;
                }
            }
            uscVar.finishFragment();
        } else if (i == 2) {
            uscVar.K0();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uscVar.getParentActivity());
            TL_account.Password password = uscVar.X;
            if (password != null && password.has_password) {
                M0 = xo6.M0(2131752529, null);
            } else {
                M0 = xo6.M0(2131752521, null);
            }
            String M02 = xo6.M0(2131752528, null);
            String M03 = xo6.M0(2131754946, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            efVar.V = M02;
            alertDialog$Builder.j(M03, new jzb(this, (byte) 14));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            uscVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        }
    }
}
