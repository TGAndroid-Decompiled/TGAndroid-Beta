package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class by7 implements tf9, vd {
    public final NotificationsSettingsActivity a;

    public by7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        this.a.A0(f, i, view);
    }

    @Override
    public final void o(de deVar, int i) {
        this.a.C0();
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
