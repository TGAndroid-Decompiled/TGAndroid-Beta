package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class qha implements lb1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public qha(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final boolean C(String str, eb1 eb1Var) {
        this.a = null;
        this.b = null;
        pl.f3(new ts9(this, str, eb1Var, (byte) 19), 750L);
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
                sessionsActivity.p0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.r0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            pl.e3(new pha(this, (byte) 0));
        }
    }

    @Override
    public final void m0(sm7 sm7Var) {
    }

    @Override
    public final void onDismiss() {
    }
}
