package defpackage;

import org.telegram.ui.SessionsActivity;
public final class sia implements d8f {
    public final byte a;
    public final SessionsActivity b;

    public sia(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                e3d e3dVar = (e3d) obj;
                if (e3dVar != null) {
                    sessionsActivity.f = e3dVar.connected_bots;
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
