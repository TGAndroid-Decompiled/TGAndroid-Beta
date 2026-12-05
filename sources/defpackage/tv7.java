package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class tv7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public tv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof jsb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((yv7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((jsb) view).b(notificationsCustomSettingsActivity.g0(), ag6.M0(2131748732, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof bub) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((yv7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    bub bubVar = (bub) view;
                    bubVar.c(ag6.M0(2131746772, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, bubVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof bub) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((yv7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    bub bubVar2 = (bub) view;
                    bubVar2.c(ag6.M0(2131747580, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, bubVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
        }
    }
}
