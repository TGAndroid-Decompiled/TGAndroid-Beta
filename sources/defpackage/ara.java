package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class ara implements View.OnClickListener {
    public final qsa a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final bra d;

    public ara(bra braVar, qsa qsaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = braVar;
        this.a = qsaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = uo6.M0(2131743653, null);
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        efVar.V = uo6.M0(2131754026, null);
        alertDialog$Builder.j(uo6.M0(2131743658, null), new jk8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        this.c.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
    }
}
