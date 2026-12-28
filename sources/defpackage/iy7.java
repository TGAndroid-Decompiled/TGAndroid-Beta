package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class iy7 implements ze9, re {
    public final NotificationsSettingsActivity a;

    public iy7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        this.a.H0(f, i, view);
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.a.J0();
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
