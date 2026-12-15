package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class gia implements View.OnClickListener {
    public final xja a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final hia d;

    public gia(hia hiaVar, xja xjaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = hiaVar;
        this.a = xjaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = fi6.M0(2131743760, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = fi6.M0(2131754058, null);
        alertDialog$Builder.j(fi6.M0(2131743765, null), new bd8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
        }
    }
}
