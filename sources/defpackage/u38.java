package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class u38 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final g48 c;
    public final View d;

    public u38(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, g48 g48Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = g48Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        g48 g48Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.w0(g48Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.m0(g48Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.s0(g48Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.t0(g48Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.m0(g48Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.w0(g48Var, view, true);
                return;
        }
    }

    public u38(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, g48 g48Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = g48Var;
        this.d = view;
    }
}
