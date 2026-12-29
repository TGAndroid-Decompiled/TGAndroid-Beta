package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class ez7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final qz7 c;
    public final View d;

    public ez7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qz7 qz7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qz7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        qz7 qz7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(qz7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.n0(qz7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.t0(qz7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.u0(qz7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.n0(qz7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.x0(qz7Var, view, true);
                return;
        }
    }

    public ez7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qz7 qz7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qz7Var;
        this.d = view;
    }
}
