package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class tta implements od1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public tta(SessionsActivity sessionsActivity) {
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
                sessionsActivity.x0(false);
            } else {
                sessionsActivity.d.add(0, tL_authorization);
            }
            sessionsActivity.z0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            cn.g3(new rta(this, (byte) 0));
        }
    }

    @Override
    public final boolean L(String str, hd1 hd1Var) {
        this.a = null;
        this.b = null;
        cn.h3(new sta(this, str, hd1Var, (byte) 0), 750L);
        return true;
    }

    @Override
    public final String w0() {
        return null;
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void K0(bw7 bw7Var) {
    }
}
