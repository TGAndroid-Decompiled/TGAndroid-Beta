package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class qfa implements ya1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public qfa(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final boolean I(String str, ra1 ra1Var) {
        this.a = null;
        this.b = null;
        gl.e3(new ls9(this, str, ra1Var, (byte) 17), 750L);
        return true;
    }

    @Override
    public final String V() {
        return null;
    }

    @Override
    public final void v(String str) {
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
            gl.d3(new pfa(this, (byte) 0));
        }
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void u0(ql7 ql7Var) {
    }
}
