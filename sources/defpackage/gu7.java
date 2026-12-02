package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class gu7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final tu7 c;
    public final View d;

    public gu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, tu7 tu7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = tu7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        tu7 tu7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(tu7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.f0(tu7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.l0(tu7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.m0(tu7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.f0(tu7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.p0(tu7Var, view, true);
                return;
        }
    }

    public gu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, tu7 tu7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = tu7Var;
        this.d = view;
    }
}
