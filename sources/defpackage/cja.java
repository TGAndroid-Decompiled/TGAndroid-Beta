package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class cja implements ac1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public cja(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final String B0() {
        return null;
    }

    @Override
    public final void D(String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof aqb) {
            aqb aqbVar = (aqb) tLObject;
            boolean z = aqbVar.password_pending;
            SessionsActivity sessionsActivity = this.c;
            if (z) {
                sessionsActivity.e.add(0, aqbVar);
                sessionsActivity.Y = 4;
                sessionsActivity.x0(false);
            } else {
                sessionsActivity.d.add(0, aqbVar);
            }
            sessionsActivity.z0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            nm.h3(new bja(this, (byte) 0));
        }
    }

    @Override
    public final boolean U(String str, tb1 tb1Var) {
        this.a = null;
        this.b = null;
        nm.i3(new d89(this, str, tb1Var, (byte) 29), 750L);
        return true;
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void N0(to7 to7Var) {
    }
}
