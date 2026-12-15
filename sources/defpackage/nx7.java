package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class nx7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final zx7 c;
    public final View d;

    public nx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, zx7 zx7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = zx7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        zx7 zx7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(zx7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.g0(zx7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.m0(zx7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.n0(zx7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.g0(zx7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.q0(zx7Var, view, true);
                return;
        }
    }

    public nx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, zx7 zx7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = zx7Var;
        this.d = view;
    }
}
