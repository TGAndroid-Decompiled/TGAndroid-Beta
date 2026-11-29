package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class or7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final bs7 c;
    public final View d;

    public or7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, bs7 bs7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = bs7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        bs7 bs7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(bs7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.f0(bs7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.l0(bs7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.m0(bs7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.f0(bs7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.p0(bs7Var, view, true);
                return;
        }
    }

    public or7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, bs7 bs7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = bs7Var;
        this.d = view;
    }
}
