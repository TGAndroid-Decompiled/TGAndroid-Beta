package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class rt7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public rt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof bqb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((xt7) arrayList.get(i)).h = notificationsCustomSettingsActivity.f0();
                    }
                    ((bqb) view).b(notificationsCustomSettingsActivity.f0(), ve6.M0(2131748735, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.p0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof trb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((xt7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.g0();
                    }
                    trb trbVar = (trb) view;
                    trbVar.c(ve6.M0(2131746817, "PopupNotification"), notificationsCustomSettingsActivity.g0(), true, trbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.p0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof trb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((xt7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    trb trbVar2 = (trb) view;
                    trbVar2.c(ve6.M0(2131747625, "NotificationsImportance"), notificationsCustomSettingsActivity.h0(), true, trbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.p0(true);
                return;
        }
    }
}
