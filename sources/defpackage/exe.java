package defpackage;

import android.view.View;
public final class exe implements View.OnClickListener {
    public final xxe a;

    public exe(xxe xxeVar) {
        this.a = xxeVar;
    }

    @Override
    public final void onClick(View view) {
        xxe xxeVar = this.a;
        if (xxeVar.Q) {
            qk.g0(xxeVar, -xxeVar.a, null, xxeVar.e(), null, false, xxeVar.N, new rg1(this, (byte) 7), xxeVar.getResourceProvider());
            return;
        }
        xxeVar.getMessagesController().k(xxeVar.a, xxeVar.getUserConfig().f(), null, xxeVar, false, new jt4(xxeVar, (byte) 3), new ywe(xxeVar));
        ex7.e().k(ex7.R4, new Object[0]);
        xxeVar.a1(false);
    }
}
