package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class asa implements View.OnClickListener {
    public final qta a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final bsa d;

    public asa(bsa bsaVar, qta qtaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = bsaVar;
        this.a = qtaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = xo6.M0(2131743650, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        efVar.V = xo6.M0(2131754026, null);
        alertDialog$Builder.j(xo6.M0(2131743655, null), new kl8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        this.c.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }
}
