package defpackage;

import org.telegram.ui.SessionsActivity;
public final class eea implements yjf {
    public final byte a;
    public final SessionsActivity b;

    public eea(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                aed aedVar = (aed) obj;
                if (aedVar != null) {
                    sessionsActivity.f = aedVar.connected_bots;
                    if (sessionsActivity.a != null) {
                        sessionsActivity.y0();
                        sessionsActivity.a.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                sessionsActivity.u0((Boolean) obj);
                return;
        }
    }
}
