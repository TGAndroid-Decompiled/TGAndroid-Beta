package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class bea implements View.OnClickListener {
    public final rfa a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final cea d;

    public bea(cea ceaVar, rfa rfaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = ceaVar;
        this.a = rfaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = ve6.M0(2131743849, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = ve6.M0(2131754058, null);
        alertDialog$Builder.j(ve6.M0(2131743854, null), new x88(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        this.c.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }
}
