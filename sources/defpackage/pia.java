package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class pia implements vb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public pia(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final void A(String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            boolean z = tL_authorization.password_pending;
            SessionsActivity sessionsActivity = this.c;
            if (z) {
                sessionsActivity.e.add(0, tL_authorization);
                sessionsActivity.V = 4;
                sessionsActivity.q0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.s0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            am.f3(new oia(this, (byte) 0));
        }
    }

    @Override
    public final boolean K(String str, ob1 ob1Var) {
        this.a = null;
        this.b = null;
        am.g3(new ep9((Object) this, str, (Object) ob1Var, (byte) 20), 750L);
        return true;
    }

    @Override
    public final String d0() {
        return null;
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void w0(rn7 rn7Var) {
    }
}
