package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class u48 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final h58 c;
    public final View d;

    public u48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, h58 h58Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = h58Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        h58 h58Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(h58Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.m0(h58Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.s0(h58Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.t0(h58Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.m0(h58Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.x0(h58Var, view, true);
                return;
        }
    }

    public u48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, h58 h58Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = h58Var;
        this.d = view;
    }
}
