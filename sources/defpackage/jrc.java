package defpackage;

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class jrc extends d6 {
    public final lrc a;

    public jrc(lrc lrcVar) {
        this.a = lrcVar;
    }

    @Override
    public final void b(int i) {
        String M0;
        dx5 dx5Var;
        lrc lrcVar = this.a;
        if (i == -1) {
            if (lrcVar.M >= 0) {
                dx5Var = ((e) lrcVar).parentLayout;
                if (dx5Var.getFragmentStack().size() == 1) {
                    lrcVar.P0();
                    return;
                }
            }
            lrcVar.finishFragment();
        } else if (i == 2) {
            lrcVar.K0();
        } else if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
            TL_account.Password password = lrcVar.X;
            if (password != null && password.has_password) {
                M0 = uo6.M0(2131752529, null);
            } else {
                M0 = uo6.M0(2131752521, null);
            }
            String M02 = uo6.M0(2131752528, null);
            String M03 = uo6.M0(2131754946, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            efVar.V = M02;
            alertDialog$Builder.j(M03, new p0c(this, (byte) 13));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            lrcVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
            }
        }
    }
}
