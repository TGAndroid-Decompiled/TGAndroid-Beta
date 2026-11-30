package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class gr7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public gr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof nnb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((lr7) arrayList.get(i)).h = notificationsCustomSettingsActivity.e0();
                    }
                    ((nnb) view).b(notificationsCustomSettingsActivity.e0(), sc6.M0(2131748735, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.o0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof gpb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((lr7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.f0();
                    }
                    gpb gpbVar = (gpb) view;
                    gpbVar.c(sc6.M0(2131746817, "PopupNotification"), notificationsCustomSettingsActivity.f0(), true, gpbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.o0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof gpb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((lr7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.g0();
                    }
                    gpb gpbVar2 = (gpb) view;
                    gpbVar2.c(sc6.M0(2131747625, "NotificationsImportance"), notificationsCustomSettingsActivity.g0(), true, gpbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.o0(true);
                return;
        }
    }
}
