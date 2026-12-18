package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class bsa implements pc1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public bsa(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final void C(String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            boolean z = tL_authorization.password_pending;
            SessionsActivity sessionsActivity = this.c;
            if (z) {
                sessionsActivity.e.add(0, tL_authorization);
                sessionsActivity.Y = 4;
                sessionsActivity.w0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.y0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            cm.f3(new asa(this, (byte) 0));
        }
    }

    @Override
    public final boolean M(String str, ic1 ic1Var) {
        this.a = null;
        this.b = null;
        cm.g3(new es9(this, str, ic1Var, (byte) 25), 750L);
        return true;
    }

    @Override
    public final String O0() {
        return null;
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void x1(pu7 pu7Var) {
    }
}
