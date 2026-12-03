package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class qea implements View.OnClickListener {
    public final gga a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final rea d;

    public qea(rea reaVar, gga ggaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = reaVar;
        this.a = ggaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = of6.M0(2131743843, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = M0;
        pdVar.S = of6.M0(2131754058, null);
        alertDialog$Builder.j(of6.M0(2131743848, null), new n98(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        this.c.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }
}
