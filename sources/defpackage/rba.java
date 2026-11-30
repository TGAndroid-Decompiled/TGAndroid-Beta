package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class rba implements View.OnClickListener {
    public final hda a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final sba d;

    public rba(sba sbaVar, hda hdaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = sbaVar;
        this.a = hdaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.m1.getParentActivity());
        String M0 = sc6.M0(2131743849, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = sc6.M0(2131754058, null);
        alertDialog$Builder.j(sc6.M0(2131743854, null), new n68(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        this.c.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }
}
