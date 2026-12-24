package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class t58 implements jo9, we {
    public final NotificationsSettingsActivity a;

    public t58(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        this.a.H0(f, i, view);
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.J0();
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
