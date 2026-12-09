package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class eha implements View.OnClickListener {
    public final uia a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final fha d;

    public eha(fha fhaVar, uia uiaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = fhaVar;
        this.a = uiaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = kh6.M0(2131743790, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = kh6.M0(2131754058, null);
        alertDialog$Builder.j(kh6.M0(2131743795, null), new ic8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, null);
        }
    }
}
