package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class qu7 implements ac9, md {
    public final NotificationsSettingsActivity a;

    public qu7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        this.a.z0(f, i, view);
    }

    @Override
    public final void n(pd pdVar, int i) {
        this.a.B0();
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
