package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class qx7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final cy7 c;
    public final View d;

    public qx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cy7 cy7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cy7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        cy7 cy7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(cy7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.g0(cy7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.m0(cy7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.n0(cy7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.g0(cy7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.q0(cy7Var, view, true);
                return;
        }
    }

    public qx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cy7 cy7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cy7Var;
        this.d = view;
    }
}
