package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vhc extends d6 {
    public final xhc a;

    public vhc(xhc xhcVar) {
        this.a = xhcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        ir5 ir5Var;
        xhc xhcVar = this.a;
        if (i == -1) {
            if (xhcVar.J >= 0) {
                ir5Var = ((e) xhcVar).parentLayout;
                if (ir5Var.getFragmentStack().size() == 1) {
                    xhcVar.I0();
                    return;
                }
            }
            xhcVar.finishFragment();
        } else if (i == 2) {
            xhcVar.D0();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xhcVar.getParentActivity());
            TL_account.Password password = xhcVar.U;
            if (password != null && password.has_password) {
                M0 = ki6.M0(2131752561, null);
            } else {
                M0 = ki6.M0(2131752553, null);
            }
            String M02 = ki6.M0(2131752560, null);
            String M03 = ki6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new h3c(this, (byte) 4));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            xhcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, null);
            }
        }
    }
}
