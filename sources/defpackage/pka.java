package defpackage;

import org.telegram.ui.SessionsActivity;
public final class pka implements Runnable {
    public final byte a;
    public final SessionsActivity b;
    public final boolean c;

    public pka(SessionsActivity sessionsActivity, boolean z, byte b) {
        this.a = b;
        this.b = sessionsActivity;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                sessionsActivity.x0(z);
                return;
            default:
                sessionsActivity.x0(z);
                return;
        }
    }
}
