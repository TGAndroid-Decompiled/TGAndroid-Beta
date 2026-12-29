package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class fja extends dz0 {
    public isb k1;
    public SessionsActivity l1;
    public lc9 m1;

    public final void A0() {
        ?? tLMethod = new TLMethod();
        isb isbVar = this.k1;
        tLMethod.encrypted_requests_disabled = isbVar.encrypted_requests_disabled;
        tLMethod.call_requests_disabled = isbVar.call_requests_disabled;
        tLMethod.flags = 3;
        tLMethod.hash = isbVar.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new bg1((byte) 2));
    }

    @Override
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131751690, null)}, new zi(this, str, (byte) 11));
        alertDialog$Builder.o();
    }
}
