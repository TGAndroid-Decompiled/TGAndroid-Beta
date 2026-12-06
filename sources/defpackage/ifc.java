package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ifc extends d6 {
    public final lfc a;

    public ifc(lfc lfcVar) {
        this.a = lfcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        fp5 fp5Var;
        lfc lfcVar = this.a;
        if (i == -1) {
            if (lfcVar.H >= 0) {
                fp5Var = ((e) lfcVar).parentLayout;
                if (fp5Var.getFragmentStack().size() == 1) {
                    lfcVar.N0();
                    return;
                }
            }
            lfcVar.finishFragment();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lfcVar.getParentActivity());
            TL_account.Password password = lfcVar.V;
            if (password != null && password.has_password) {
                M0 = fg6.M0(2131752560, null);
            } else {
                M0 = fg6.M0(2131752552, null);
            }
            String M02 = fg6.M0(2131752559, null);
            String M03 = fg6.M0(2131754946, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = M0;
            wdVar.S = M02;
            alertDialog$Builder.j(M03, new a1c(this, (byte) 3));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            lfcVar.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        }
    }
}
