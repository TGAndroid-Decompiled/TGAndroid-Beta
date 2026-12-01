package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class st7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public st7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = view;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        View view = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = notificationsCustomSettingsActivity.J;
                if (view instanceof dqb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((yt7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((dqb) view).b(notificationsCustomSettingsActivity.g0(), ue6.M0(2131748735, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof vrb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((yt7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    vrb vrbVar = (vrb) view;
                    vrbVar.c(ue6.M0(2131746815, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, vrbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof vrb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((yt7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    vrb vrbVar2 = (vrb) view;
                    vrbVar2.c(ue6.M0(2131747623, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, vrbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
        }
    }
}
