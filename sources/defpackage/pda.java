package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class pda implements mb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public pda(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final boolean C(String str, fb1 fb1Var) {
        this.a = null;
        this.b = null;
        hm.d3(new cu9(this, str, fb1Var, (byte) 12), 750L);
        return true;
    }

    @Override
    public final String e0() {
        return null;
    }

    @Override
    public final void s(String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            boolean z = tL_authorization.password_pending;
            SessionsActivity sessionsActivity = this.c;
            if (z) {
                sessionsActivity.e.add(0, tL_authorization);
                sessionsActivity.V = 4;
                sessionsActivity.p0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.r0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            hm.c3(new oda(this, (byte) 0));
        }
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void L0(jk7 jk7Var) {
    }
}
