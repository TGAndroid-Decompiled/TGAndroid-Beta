package defpackage;

import org.telegram.ui.SessionsActivity;
public final class ata implements qhe {
    public final byte a;
    public final SessionsActivity b;

    public ata(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                zgc zgcVar = (zgc) obj;
                if (zgcVar != null) {
                    sessionsActivity.f = zgcVar.connected_bots;
                    if (sessionsActivity.a != null) {
                        sessionsActivity.z0();
                        sessionsActivity.a.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                sessionsActivity.v0((Boolean) obj);
                return;
        }
    }
}
