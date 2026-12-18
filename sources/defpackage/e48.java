package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class e48 implements qm9, wd {
    public final NotificationsSettingsActivity a;

    public e48(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        this.a.H0(f, i, view);
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.J0();
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
