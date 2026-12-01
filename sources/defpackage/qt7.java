package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class qt7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final du7 c;
    public final View d;

    public qt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, du7 du7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = du7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        du7 du7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(du7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.f0(du7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.l0(du7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.m0(du7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.f0(du7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.p0(du7Var, view, true);
                return;
        }
    }

    public qt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, du7 du7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = du7Var;
        this.d = view;
    }
}
