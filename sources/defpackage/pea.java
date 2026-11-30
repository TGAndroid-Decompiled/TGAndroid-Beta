package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class pea implements ma1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public pea(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final boolean C(String str, fa1 fa1Var) {
        this.a = null;
        this.b = null;
        hl.e3(new oq9(this, str, fa1Var, (byte) 18), 750L);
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
                sessionsActivity.o0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.q0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            hl.d3(new oea(this, (byte) 0));
        }
    }

    @Override
    public final void L0(qk7 qk7Var) {
    }

    @Override
    public final void onDismiss() {
    }
}
