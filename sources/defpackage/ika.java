package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class ika implements View.OnClickListener {
    public final ama a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final jka d;

    public ika(jka jkaVar, ama amaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = jkaVar;
        this.a = amaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = wi6.M0(2131743681, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = wi6.M0(2131754058, null);
        alertDialog$Builder.j(wi6.M0(2131743686, null), new ve8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        this.c.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
    }
}
