package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class rx7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final dy7 c;
    public final View d;

    public rx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, dy7 dy7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = dy7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        dy7 dy7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(dy7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.g0(dy7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.m0(dy7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.n0(dy7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.g0(dy7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.q0(dy7Var, view, true);
                return;
        }
    }

    public rx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, dy7 dy7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = dy7Var;
        this.d = view;
    }
}
