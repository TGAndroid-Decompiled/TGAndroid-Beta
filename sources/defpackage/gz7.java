package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class gz7 implements qh9, vd {
    public final NotificationsSettingsActivity a;

    public gz7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        this.a.A0(f, i, view);
    }

    @Override
    public final void u(de deVar, int i) {
        this.a.C0();
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
