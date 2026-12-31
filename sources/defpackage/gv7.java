package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class gv7 implements gb9, te {
    public final NotificationsSettingsActivity a;

    public gv7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        this.a.H0(f, i, view);
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.a.J0();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
