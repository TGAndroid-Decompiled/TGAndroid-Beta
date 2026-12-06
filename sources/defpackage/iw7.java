package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class iw7 implements rd9, td {
    public final NotificationsSettingsActivity a;

    public iw7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        this.a.z0(f, i, view);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        this.a.B0();
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
