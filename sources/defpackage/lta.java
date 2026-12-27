package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class lta implements id1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public lta(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final boolean C(String str, bd1 bd1Var) {
        this.a = null;
        this.b = null;
        an.i3(new kta(this, str, bd1Var, (byte) 0), 750L);
        return true;
    }

    @Override
    public final String Y() {
        return null;
    }

    @Override
    public final void t(String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            boolean z = tL_authorization.password_pending;
            SessionsActivity sessionsActivity = this.c;
            if (z) {
                sessionsActivity.e.add(0, tL_authorization);
                sessionsActivity.Y = 4;
                sessionsActivity.x0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.z0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            an.h3(new jta(this, (byte) 0));
        }
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void C0(xv7 xv7Var) {
    }
}
