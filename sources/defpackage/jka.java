package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_changeAuthorizationSettings;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class jka extends ry0 {
    public TLRPC.TL_authorization h1;
    public SessionsActivity i1;
    public fd9 j1;

    public final void A0() {
        TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
        TLRPC.TL_authorization tL_authorization = this.h1;
        tLMethod_account_changeAuthorizationSettings.encrypted_requests_disabled = tL_authorization.encrypted_requests_disabled;
        tLMethod_account_changeAuthorizationSettings.call_requests_disabled = tL_authorization.call_requests_disabled;
        tLMethod_account_changeAuthorizationSettings.flags = 3;
        tLMethod_account_changeAuthorizationSettings.hash = tL_authorization.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new eh2((byte) 0));
    }

    @Override
    public final void show() {
        super.show();
        this.j1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{wi6.M0(2131751723, null)}, new ii(this, str, (byte) 11));
        alertDialog$Builder.o();
    }
}
