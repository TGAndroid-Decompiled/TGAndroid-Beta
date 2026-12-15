package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class thc extends d6 {
    public final vhc a;

    public thc(vhc vhcVar) {
        this.a = vhcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        gr5 gr5Var;
        vhc vhcVar = this.a;
        if (i == -1) {
            if (vhcVar.J >= 0) {
                gr5Var = ((e) vhcVar).parentLayout;
                if (gr5Var.getFragmentStack().size() == 1) {
                    vhcVar.I0();
                    return;
                }
            }
            vhcVar.finishFragment();
        } else if (i == 2) {
            vhcVar.D0();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
            TL_account.Password password = vhcVar.U;
            if (password != null && password.has_password) {
                M0 = ii6.M0(2131752561, null);
            } else {
                M0 = ii6.M0(2131752553, null);
            }
            String M02 = ii6.M0(2131752560, null);
            String M03 = ii6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new f3c(this, (byte) 4));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            vhcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, null);
            }
        }
    }
}
