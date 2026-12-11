package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class sw7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public sw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof htb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((xw7) arrayList.get(i)).h = notificationsCustomSettingsActivity.h0();
                    }
                    ((htb) view).b(notificationsCustomSettingsActivity.h0(), jh6.M0(2131748716, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof avb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((xw7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    avb avbVar = (avb) view;
                    avbVar.c(jh6.M0(2131746756, "PopupNotification"), notificationsCustomSettingsActivity.i0(), true, avbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof avb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((xw7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.j0();
                    }
                    avb avbVar2 = (avb) view;
                    avbVar2.c(jh6.M0(2131747564, "NotificationsImportance"), notificationsCustomSettingsActivity.j0(), true, avbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
        }
    }
}
