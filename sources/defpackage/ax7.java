package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class ax7 implements ne9, ud {
    public final NotificationsSettingsActivity a;

    public ax7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        this.a.A0(f, i, view);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        this.a.C0();
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
