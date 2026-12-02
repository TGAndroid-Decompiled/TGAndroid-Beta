package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class cea implements View.OnClickListener {
    public final sfa a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final dea d;

    public cea(dea deaVar, sfa sfaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = deaVar;
        this.a = sfaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = ue6.M0(2131743844, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = ue6.M0(2131754058, null);
        alertDialog$Builder.j(ue6.M0(2131743849, null), new y88(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        this.c.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, null);
        }
    }
}
