package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class cka implements yb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public cka(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final void I(String str) {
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
            bm.f3(new bka(this, (byte) 0));
        }
    }

    @Override
    public final String c1() {
        return null;
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        this.a = null;
        this.b = null;
        bm.g3(new eq9(this, str, rb1Var, (byte) 22), 750L);
        return true;
    }

    @Override
    public final void P1(ro7 ro7Var) {
    }

    @Override
    public final void onDismiss() {
    }
}
