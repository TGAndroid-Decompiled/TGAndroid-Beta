package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class o58 implements do9, ve {
    public final NotificationsSettingsActivity a;

    public o58(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        this.a.H0(f, i, view);
    }

    @Override
    public final void o(df dfVar, int i) {
        this.a.J0();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
