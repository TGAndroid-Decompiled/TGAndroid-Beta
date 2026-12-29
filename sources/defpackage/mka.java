package defpackage;

import org.telegram.ui.SessionsActivity;
public final class mka implements ubf {
    public final byte a;
    public final SessionsActivity b;

    public mka(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                y5d y5dVar = (y5d) obj;
                if (y5dVar != null) {
                    sessionsActivity.f = y5dVar.connected_bots;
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
