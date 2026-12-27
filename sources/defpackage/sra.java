package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class sra implements View.OnClickListener {
    public final ita a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final tra d;

    public sra(tra traVar, ita itaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = traVar;
        this.a = itaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = qo6.M0(2131743653, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = qo6.M0(2131754026, null);
        alertDialog$Builder.j(qo6.M0(2131743658, null), new fl8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        this.c.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }
}
