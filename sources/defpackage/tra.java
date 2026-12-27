package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class tra extends d01 {
    public TLRPC.TL_authorization k1;
    public SessionsActivity l1;
    public tj9 m1;

    public final void A0() {
        ?? tLMethod = new TLMethod();
        TLRPC.TL_authorization tL_authorization = this.k1;
        tLMethod.encrypted_requests_disabled = tL_authorization.encrypted_requests_disabled;
        tLMethod.call_requests_disabled = tL_authorization.call_requests_disabled;
        tLMethod.flags = 3;
        tLMethod.hash = tL_authorization.hash;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new cj2((byte) 0));
    }

    @Override
    public final void show() {
        super.show();
        this.m1.d();
    }

    public final void z0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        alertDialog$Builder.e(new CharSequence[]{qo6.M0(2131751690, null)}, new ij(this, str, (byte) 11));
        alertDialog$Builder.o();
    }
}
