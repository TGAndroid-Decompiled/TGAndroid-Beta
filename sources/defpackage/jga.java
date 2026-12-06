package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class jga implements View.OnClickListener {
    public final zha a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final kga d;

    public jga(kga kgaVar, zha zhaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = kgaVar;
        this.a = zhaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = fg6.M0(2131743799, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = M0;
        wdVar.S = fg6.M0(2131754058, null);
        alertDialog$Builder.j(fg6.M0(2131743804, null), new db8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        this.c.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }
}
