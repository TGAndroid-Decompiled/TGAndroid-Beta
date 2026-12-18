package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class jqa implements View.OnClickListener {
    public final zra a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final kqa d;

    public jqa(kqa kqaVar, zra zraVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = kqaVar;
        this.a = zraVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.l1.getParentActivity());
        String M0 = on6.M0(2131743724, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(2131754058, null);
        alertDialog$Builder.j(on6.M0(2131743729, null), new xj8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        this.c.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }
}
