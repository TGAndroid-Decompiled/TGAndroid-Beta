package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class d58 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final q58 c;
    public final View d;

    public d58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, q58 q58Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = q58Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        q58 q58Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(q58Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.n0(q58Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.t0(q58Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.u0(q58Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.n0(q58Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.x0(q58Var, view, true);
                return;
        }
    }

    public d58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, q58 q58Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = q58Var;
        this.d = view;
    }
}
