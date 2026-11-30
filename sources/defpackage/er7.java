package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class er7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final qr7 c;
    public final View d;

    public er7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qr7 qr7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qr7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        qr7 qr7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.n0(qr7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.d0(qr7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.j0(qr7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.k0(qr7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.d0(qr7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.n0(qr7Var, view, true);
                return;
        }
    }

    public er7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qr7 qr7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qr7Var;
        this.d = view;
    }
}
