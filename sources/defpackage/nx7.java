package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class nx7 implements we9, vd {
    public final NotificationsSettingsActivity a;

    public nx7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        this.a.z0(f, i, view);
    }

    @Override
    public final void m(de deVar, int i) {
        this.a.B0();
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
