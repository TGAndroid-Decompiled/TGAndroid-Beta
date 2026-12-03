package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ldc extends d6 {
    public final odc a;

    public ldc(odc odcVar) {
        this.a = odcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        qo5 qo5Var;
        odc odcVar = this.a;
        if (i == -1) {
            if (odcVar.H >= 0) {
                qo5Var = ((e) odcVar).parentLayout;
                if (qo5Var.getFragmentStack().size() == 1) {
                    odcVar.N0();
                    return;
                }
            }
            odcVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(odcVar.getParentActivity());
            TL_account.Password password = odcVar.V;
            if (password != null && password.has_password) {
                M0 = of6.M0(2131752559, null);
            } else {
                M0 = of6.M0(2131752551, null);
            }
            String M02 = of6.M0(2131752558, null);
            String M03 = of6.M0(2131754946, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = M0;
            pdVar.S = M02;
            alertDialog$Builder.j(M03, new dzb(this, (byte) 3));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            odcVar.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }
}
